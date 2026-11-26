package com.qazaqtour.app.data

import androidx.compose.runtime.mutableStateListOf

data class ProblemReport(val placeId: String, val type: String, val comment: String)

val PROBLEM_TYPES = listOf("Мусор", "Закрыто", "Опасно", "Дорога")

object ProblemStore {
    val reports = mutableStateListOf<ProblemReport>()

    fun add(report: ProblemReport) {
        reports.add(0, report)
    }
}
