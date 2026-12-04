package com.example.askly.data

import com.example.askly.data.model.QuestionModel

data class QuestionPermissions(
    val isAuthor: Boolean = false,
    val canEdit: Boolean = false,
    val canDelete: Boolean = false,
    val canRestore: Boolean = false,
    val canUpvote: Boolean = false,
    val hasUpvoted: Boolean = false,
    val canViewInArchive: Boolean = false
)

fun QuestionModel.permissionsFor(
    uid: String?,
    isClassroomOwner: Boolean
): QuestionPermissions {
    if (uid.isNullOrEmpty()) return QuestionPermissions()

    val isAuthor = authorId == uid
    val deletedByMe = deletedBy == uid

    return QuestionPermissions(
        isAuthor = isAuthor,
        canEdit = isAuthor && !isDeleted,
        canDelete = (isAuthor || isClassroomOwner) && !isDeleted,
        canRestore = isDeleted && (deletedByMe || isClassroomOwner),
        canUpvote = !isDeleted && !isAuthor,
        hasUpvoted = uid in upvotedBy,
        canViewInArchive = isDeleted && (isAuthor || isClassroomOwner)
    )
}
