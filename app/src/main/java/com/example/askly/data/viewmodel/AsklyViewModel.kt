package com.example.askly.data.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.askly.data.ClassroomPermissions
import com.example.askly.data.QuestionPermissions
import com.example.askly.data.model.ClassroomModel
import com.example.askly.data.model.QuestionModel
import com.example.askly.data.model.RosterModel
import com.example.askly.data.model.SettingsModel
import com.example.askly.data.model.UpvoteModel
import com.example.askly.data.permissionsFor
import com.example.askly.data.repository.AsklyRepository
import com.example.askly.data.repository.AuthRepository
import kotlinx.coroutines.launch

class AsklyViewModel(
    private val asklyRepository: AsklyRepository,
    private val authRepository: AuthRepository
) : ViewModel() {
    private val _questions = mutableStateOf<List<QuestionModel>>(emptyList())
    val questions: State<List<QuestionModel>> = _questions

    private var _rawQuestions: List<QuestionModel> = emptyList()
    private var _upvotes: List<UpvoteModel> = emptyList()

    private val _classrooms = mutableStateOf<List<ClassroomModel>>(emptyList())
    private val _rosters = mutableStateOf<List<RosterModel>>(emptyList())

    private val _currentUid = mutableStateOf<String?>(authRepository.currentUid())
    val currentUid: State<String?> = _currentUid

    private val _settings = mutableStateOf(asklyRepository.getSettings())
    val settings: State<SettingsModel> = _settings

    var selectedClassroomId by mutableStateOf("")

    init {
        authRepository.addUidListener { uid ->
            _currentUid.value = uid
            if (uid != null) {
                getQuestion()
                getClassroom()
                getRoster()
                getUpvote()
            }
        }
    }

    // QUESTION ==============================================
    fun getQuestion() {
        viewModelScope.launch {
            asklyRepository.getQuestion { result ->
                _rawQuestions = result
                mergeUpvotes()
            }
        }
    }

    fun addQuestion (
        question: String,
    ) {
        viewModelScope.launch {
            val uid = authRepository.ensureSignedIn()

            if (uid != null && selectedClassroomId != "") {
                asklyRepository.questionAdd(
                    QuestionModel(
                        questionId = "",
                        classroomId = selectedClassroomId,
                        authorId = uid,
                        questionText = question
                    )
                )
            }
        }
    }

    fun deleteQuestion (questionId: String) {
        viewModelScope.launch {
            val uid = currentUid.value
            val question = questions.value.find {
                it.questionId == questionId
            }

            if (uid != null && question != null) {
                if (permissionsOf(question).canDelete) {
                    asklyRepository.questionRemove(question, uid)
                }
            }
        }
    }

    fun restoreQuestion (questionId: String) {
        viewModelScope.launch {
            val question = questions.value.find {
                it.questionId == questionId
            }

            if (question != null) {
                if (permissionsOf(question).canRestore) {
                    asklyRepository.questionRestore(question)
                }
            }
        }
    }

    fun updateQuestion (
        id: String,
        text: String
    ) {
        viewModelScope.launch {
            val question = questions.value.find {
                it.questionId == id
            }

            if (question != null && text.isNotBlank()) {
                if (permissionsOf(question).canEdit) {
                    asklyRepository.questionEdit(
                        question.copy(questionText = text)
                    )
                }
            }
        }
    }


    // CLASSROOM ==============================================
    val ownedClassrooms: List<ClassroomModel>
        get() {
            val uid = currentUid.value
            return _classrooms.value.filter { it.ownerId == uid && !it.isDeleted }
        }

    val joinedClassrooms: List<ClassroomModel>
        get() {
            val uid = currentUid.value
            val joinedIds = _rosters.value
                .filter { it.userId == uid }
                .map { it.classroomId }
            return _classrooms.value.filter {
                joinedIds.contains(it.classroomId) && !it.isDeleted
            }
        }

    val selectedClassroom: ClassroomModel?
        get() = _classrooms.value.find {
            it.classroomId == selectedClassroomId && !it.isDeleted
        }

    fun isClassroomOwner(classroomId: String): Boolean {
        val uid = currentUid.value
        return _classrooms.value.any {
            it.classroomId == classroomId && it.ownerId == uid
        }
    }

    fun permissionsOf(question: QuestionModel): QuestionPermissions {
        return question.permissionsFor(
            uid = currentUid.value,
            isClassroomOwner = isClassroomOwner(question.classroomId)
        )
    }

    fun permissionsOf(classroom: ClassroomModel): ClassroomPermissions {
        val uid = currentUid.value
        return classroom.permissionsFor(
            uid = uid,
            isStudent = _rosters.value.any {
                it.userId == uid && it.classroomId == classroom.classroomId
            }
        )
    }

    fun getClassroom() {
        viewModelScope.launch {
            asklyRepository.getClassroom { result ->
                _classrooms.value = result
            }
        }
    }

    fun createClassroom(
        classroomName: String,
        professor: String,
        joinCode: String,
        onDone: () -> Unit
    ) {
        viewModelScope.launch {
            val uid = currentUid.value

            if (uid != null && authRepository.isLogin()) {
                var code = joinCode

                if (_classrooms.value.any { it.joinCode == code }) {
                    code = generateJoinCode()
                }

                asklyRepository.classroomAdd(
                    ClassroomModel(
                        joinCode = code,
                        classroomName = classroomName,
                        professorName = professor,
                        ownerId = uid
                    )
                )
                onDone()
            }
        }
    }

    fun joinClassroom(
        code: String,
        onResult: (Boolean) -> Unit
    ) {
        viewModelScope.launch {
            val uid = authRepository.ensureSignedIn()
            val classroom = if (uid != null)
                asklyRepository.findClassroomByCode(code.trim().uppercase()) else null

            if (uid != null && classroom != null && !classroom.isDeleted) {
                try {
                    asklyRepository.rosterAdd(
                        RosterModel(
                            userId = uid,
                            classroomId = classroom.classroomId
                        )
                    )
                    selectedClassroomId = classroom.classroomId
                    onResult(true)
                } catch (e: Exception) {
                    println("Join failed: ${e.message}")
                    onResult(false)
                }
            } else onResult(false)
        }
    }

    fun deleteClassroom(
        classroomId: String,
        onDone: () -> Unit
    ) {
        viewModelScope.launch {
            val uid = currentUid.value
            val classroom = _classrooms.value.find {
                it.classroomId == classroomId
            }

            if (uid != null && classroom != null) {
                if (permissionsOf(classroom).canDelete) {
                    try {
                        asklyRepository.classroomRemove(classroom, uid)
                        onDone()
                        selectedClassroomId = ""
                    } catch (e: Exception) {
                        println("Delete failed: ${e.message}")
                    }
                }
            }
        }
    }

    fun leaveClassroom(
        classroomId: String,
        onDone: () -> Unit
    ) {
        viewModelScope.launch {
            val uid = currentUid.value
            val classroom = _classrooms.value.find {
                it.classroomId == classroomId
            }

            if (uid != null && classroom != null) {
                if (permissionsOf(classroom).canLeave) {
                    try {
                        asklyRepository.rosterRemove(
                            RosterModel(userId = uid, classroomId = classroomId)
                        )
                        onDone()
                        selectedClassroomId = ""
                    } catch (e: Exception) {
                        println("Leave failed: ${e.message}")
                    }
                }
            }
        }
    }

    fun generateJoinCode(): String {
        val letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
        var code = ""

        while (code.length < 4 || _classrooms.value.any { it.joinCode == code }) {
            code = ""
            for (i in 1..4) {
                code += letters.random()
            }
        }
        return code
    }

    // ROSTER ==============================================
    fun getRoster() {
        viewModelScope.launch {
            asklyRepository.getRoster { result ->
                _rosters.value = result
            }
        }
    }

    // UPVOTE ==============================================
    private fun mergeUpvotes() {
        _questions.value = _rawQuestions.map { question ->
            question.copy(
                upvotedBy = _upvotes
                    .filter { it.questionId == question.questionId }
                    .map { it.userId }
            )
        }
    }

    fun getUpvote() {
        viewModelScope.launch {
            asklyRepository.getUpvote { result ->
                _upvotes = result
                mergeUpvotes()
            }
        }
    }

    fun toggleUpvote(questionId: String) {
        viewModelScope.launch {
            val uid = authRepository.ensureSignedIn()
            val question = questions.value.find {
                it.questionId == questionId
            }

            if (uid != null && question != null) {
                val upvote = UpvoteModel(questionId = questionId, userId = uid)

                try {
                    if (question.upvotedBy.contains(uid)) {
                        asklyRepository.upvoteRemove(upvote)
                    } else if (permissionsOf(question).canUpvote) {
                        asklyRepository.upvoteAdd(upvote)
                    }
                } catch (e: Exception) {
                    println("Upvote failed: ${e.message}")
                }
            }
        }
    }

    // SETTINGS ==============================================
    fun updateSettings(settings: SettingsModel) {
        _settings.value = settings
        asklyRepository.saveSettings(settings)
    }
}
