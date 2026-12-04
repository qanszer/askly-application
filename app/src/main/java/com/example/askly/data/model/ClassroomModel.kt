package com.example.askly.data.model

data class ClassroomModel (
    val classroomId: String = "",
    val joinCode: String,
    val classroomName: String,
    val professorName: String = "",
    val ownerId: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val isDeleted: Boolean = false,
    val deletedBy: String = ""
)