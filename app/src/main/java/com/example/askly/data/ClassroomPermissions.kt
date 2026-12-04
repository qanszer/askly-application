package com.example.askly.data

import com.example.askly.data.model.ClassroomModel

data class ClassroomPermissions(
    val isProfessor: Boolean = false,
    val isStudent: Boolean = false,
    val canDelete: Boolean = false,
    val canLeave: Boolean = false
)

fun ClassroomModel.permissionsFor(
    uid: String?,
    isStudent: Boolean
): ClassroomPermissions {
    if (uid.isNullOrEmpty()) return ClassroomPermissions()

    val isProfessor = ownerId == uid

    return ClassroomPermissions(
        isProfessor = isProfessor,
        isStudent = isStudent,
        canDelete = isProfessor && !isDeleted,
        canLeave = isStudent && !isProfessor && !isDeleted
    )
}
