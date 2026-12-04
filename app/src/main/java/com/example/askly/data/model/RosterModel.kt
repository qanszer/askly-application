package com.example.askly.data.model

data class RosterModel (
    val userId: String,
    val classroomId: String,
    val joinedAt: Long = System.currentTimeMillis(),
    val sortOrder: Int = 0,
    val isBlocked: Boolean = false
)