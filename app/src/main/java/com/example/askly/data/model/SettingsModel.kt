package com.example.askly.data.model

data class SettingsModel (
    val themeIndex: Int = 0,
    val textSizeIndex: Int = 1,
    val sortIndex: Int = 1,
    val confirmSingle: Boolean = false,
    val confirmMultiple: Boolean = true,
    val confirmClassrooms: Boolean = true
) {
    val defaultSort: String get() = SORT_OPTIONS.getOrElse(sortIndex) { "Newest" }

    companion object {
        val SORT_OPTIONS = listOf("Top", "Newest", "Oldest")
    }
}