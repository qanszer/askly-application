package com.example.askly.data.repository

import android.content.Context
import com.example.askly.data.model.ClassroomModel
import com.example.askly.data.model.QuestionModel
import com.example.askly.data.model.RosterModel
import com.example.askly.data.model.SettingsModel
import com.example.askly.data.model.UpvoteModel
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import java.util.Date

class AsklyRepository (context: Context) {
    private val db = FirebaseFirestore.getInstance()
    private val prefs = context.applicationContext
        .getSharedPreferences("askly_settings", Context.MODE_PRIVATE)

    // QUESTION ================================================
    suspend fun questionAdd(question : QuestionModel) {

        val question = hashMapOf(
            "classroomId" to question.classroomId,
            "authorId" to question.authorId,
            "questionText" to question.questionText,
            "submittedAt" to Date(question.submittedAt),
            "isDeleted" to question.isDeleted,
            "deletedBy" to question.deletedBy,
            "upvotedBy" to question.upvotedBy
        )

        db.collection("coll_questions")
            .add(question)
            .addOnSuccessListener {
                print("Question added successfully")
            }
            .addOnFailureListener { error ->
                print("Question addition failed: " + error)
            }
            .await()
    }

    suspend fun getQuestion(
        onResult: (List<QuestionModel>) -> Unit
    ) {

        db.collection("coll_questions")
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    println("Listen failed: ${error.message}")
                    onResult(emptyList())
                    return@addSnapshotListener
                }

                if (snapshots != null) {
                    val questions = snapshots.documents.map { document ->
                        QuestionModel(
                            questionId = document.id,
                            classroomId = document.getString("classroomId") ?: "",
                            authorId = document.getString("authorId") ?: "",
                            questionText = document.getString("questionText") ?: "",
                            submittedAt = document
                                .getTimestamp("submittedAt")?.toDate()?.time ?: 0L,
                            isDeleted = document.getBoolean("isDeleted") ?: false,
                            deletedBy = document.getString("deletedBy") ?: "",
                            upvotedBy = (document.get("upvotedBy") as? List<*>)
                                ?.filterIsInstance<String>() ?: emptyList()
                        )
                    }
                    onResult(questions)
                }
            }
    }

    suspend fun questionEdit(question : QuestionModel) {

        db.collection("coll_questions")
            .document(question.questionId)
            .update("questionText", question.questionText)
            .addOnSuccessListener {
                print("Question edited succesffuly")
            }
            .addOnFailureListener { error ->
                print("Question edit failed: " + error)
            }
            .await()
    }

    suspend fun questionRemove(
        question : QuestionModel,
        uid: String
    ) {

        db.collection("coll_questions")
            .document(question.questionId)
            .update(
                mapOf(
                    "isDeleted" to true,
                    "deletedBy" to uid
                )
            )
            .addOnSuccessListener {
                print("Question removed successfully")
            }
            .addOnFailureListener { error ->
                print("Question removal failed: " + error)
            }
            .await()
    }

    suspend fun questionRestore(question : QuestionModel) {

        db.collection("coll_questions")
            .document(question.questionId)
            .update(
                mapOf(
                    "isDeleted" to false,
                    "deletedBy" to ""
                )
            )
            .addOnSuccessListener {
                print("Question restored successfully")
            }
            .addOnFailureListener { error ->
                print("Question restoration failed: " + error)
            }
            .await()
    }


    // CLASSROOM ================================================
    suspend fun classroomAdd(classroom : ClassroomModel) {

        val classroom = hashMapOf(
            "joinCode" to classroom.joinCode,
            "classroomName" to classroom.classroomName,
            "professorName" to classroom.professorName,
            "ownerId" to classroom.ownerId,
            "createdAt" to Date(classroom.createdAt),
            "isDeleted" to classroom.isDeleted,
            "deletedBy" to classroom.deletedBy
        )

        db.collection("coll_classrooms")
            .add(classroom)
            .addOnSuccessListener {
                print("Classroom added successfully")
            }
            .addOnFailureListener { error ->
                print("Classroom addition failed: " + error)
            }
            .await()
    }

    suspend fun getClassroom(
        onResult: (List<ClassroomModel>) -> Unit
    ) {

        db.collection("coll_classrooms")
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    println("Listen failed: ${error.message}")
                    onResult(emptyList())
                    return@addSnapshotListener
                }

                if (snapshots != null) {
                    val classrooms = snapshots.documents.map { document ->
                        ClassroomModel(
                            classroomId = document.id,
                            joinCode = document.getString("joinCode") ?: "",
                            classroomName = document.getString("classroomName") ?: "",
                            professorName = document.getString("professorName") ?: "",
                            ownerId = document.getString("ownerId") ?: "",
                            createdAt = document
                                .getTimestamp("createdAt")?.toDate()?.time ?: 0L,
                            isDeleted = document.getBoolean("isDeleted") ?: false,
                            deletedBy = document.getString("deletedBy") ?: ""
                        )
                    }
                    onResult(classrooms)
                }
            }
    }

    suspend fun findClassroomByCode(code: String): ClassroomModel? {
        val doc = db.collection("coll_classrooms")
            .whereEqualTo("joinCode", code)
            .limit(1)
            .get()
            .await()
            .documents.firstOrNull() ?: return null
        return ClassroomModel(
            classroomId = doc.id,
            joinCode = doc.getString("joinCode") ?: "",
            classroomName = doc.getString("classroomName") ?: "",
            ownerId = doc.getString("ownerId") ?: "",
            createdAt = doc.getTimestamp("createdAt")?.toDate()?.time ?: 0L,
            isDeleted = doc.getBoolean("isDeleted") ?: false,
            deletedBy = doc.getString("deletedBy") ?: ""
        )
    }

    suspend fun classroomRemove(classroom : ClassroomModel, uid: String) {

        db.collection("coll_classrooms")
            .document(classroom.classroomId)
            .update(
                mapOf(
                    "isDeleted" to true,
                    "deletedBy" to uid
                )
            )
            .addOnSuccessListener {
                print("Classroom removed successfully")
            }
            .addOnFailureListener { error ->
                print("Classroom removal failed: " + error)
            }
            .await()
    }


    // ROSTER ================================================
    suspend fun rosterAdd(roster : RosterModel) {

        val rosterData = hashMapOf(
            "userId" to roster.userId,
            "classroomId" to roster.classroomId,
            "joinedAt" to Date(roster.joinedAt),
            "sortOrder" to roster.sortOrder,
            "isBlocked" to roster.isBlocked
        )

        db.collection("coll_rosters")
            .document(roster.classroomId + "_" + roster.userId)
            .set(rosterData)
            .addOnSuccessListener {
                print("Roster added successfully")
            }
            .addOnFailureListener { error ->
                print("Roster addition failed: " + error)
            }
            .await()
    }

    suspend fun rosterRemove(roster : RosterModel) {

        db.collection("coll_rosters")
            .document(roster.classroomId + "_" + roster.userId)
            .delete()
            .addOnSuccessListener {
                print("Roster removed successfully")
            }
            .addOnFailureListener { error ->
                print("Roster removal failed: " + error)
            }
            .await()
    }

    suspend fun getRoster(
        onResult: (List<RosterModel>) -> Unit
    ) {

        db.collection("coll_rosters")
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    println("Listen failed: ${error.message}")
                    onResult(emptyList())
                    return@addSnapshotListener
                }

                if (snapshots != null) {
                    val roster = snapshots.documents.map { document ->
                        RosterModel(
                            userId = document.getString("userId") ?: "",
                            classroomId = document.getString("classroomId") ?: "",
                            joinedAt = document
                                .getTimestamp("joinedAt")?.toDate()?.time ?: 0L,
                            sortOrder = (document.getLong("sortOrder") ?: 0L).toInt(),
                            isBlocked = document.getBoolean("isBlocked") ?: false
                        )
                    }
                    onResult(roster)
                }
            }
    }


    // UPVOTE ================================================
    suspend fun upvoteAdd(upvote: UpvoteModel) {

        val upvoteData = hashMapOf(
            "questionId" to upvote.questionId,
            "userId" to upvote.userId
        )

        db.collection("coll_upvotes")
            .document(upvote.questionId + "_" + upvote.userId)
            .set(upvoteData)
            .addOnSuccessListener {
                print("Upvote added successfully")
            }
            .addOnFailureListener { error ->
                print("Upvote addition failed: " + error)
            }
            .await()
    }

    suspend fun upvoteRemove(upvote: UpvoteModel) {

        db.collection("coll_upvotes")
            .document(upvote.questionId + "_" + upvote.userId)
            .delete()
            .addOnSuccessListener {
                print("Upvote removed successfully")
            }
            .addOnFailureListener { error ->
                print("Upvote removal failed: " + error)
            }
            .await()
    }

    suspend fun getUpvote(onResult: (List<UpvoteModel>) -> Unit) {

        db.collection("coll_upvotes")
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    println("Listen failed: ${error.message}")
                    onResult(emptyList())
                    return@addSnapshotListener
                }

                if (snapshots != null) {
                    val upvotes = snapshots.documents.map { document ->
                        UpvoteModel(
                            questionId = document.getString("questionId") ?: "",
                            userId = document.getString("userId") ?: ""
                        )
                    }
                    onResult(upvotes)
                }
            }
    }


    // SETTINGS ================================================
    fun getSettings(): SettingsModel {
        val default = SettingsModel()

        return SettingsModel(
            themeIndex = prefs.getInt(
                "themeIndex", default.themeIndex),
            textSizeIndex = prefs.getInt(
                "textSizeIndex", default.textSizeIndex),
            sortIndex = prefs.getInt(
                "sortIndex", default.sortIndex),
            confirmSingle = prefs.getBoolean(
                "confirmSingle", default.confirmSingle),
            confirmMultiple = prefs.getBoolean(
                "confirmMultiple", default.confirmMultiple),
            confirmClassrooms = prefs.getBoolean(
                "confirmClassrooms", default.confirmClassrooms)
        )
    }

    fun saveSettings(settings: SettingsModel) {
        prefs.edit()
            .putInt("themeIndex", settings.themeIndex)
            .putInt("textSizeIndex", settings.textSizeIndex)
            .putInt("sortIndex", settings.sortIndex)
            .putBoolean("confirmSingle", settings.confirmSingle)
            .putBoolean("confirmMultiple", settings.confirmMultiple)
            .putBoolean("confirmClassrooms", settings.confirmClassrooms)
            .apply()
    }
}