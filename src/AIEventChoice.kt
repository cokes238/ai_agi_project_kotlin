package model

data class AIEvent(
    val day: Int,
    val description: String,
    val choices: List<AIChoice>
)

data class AIChoice(
    val description: String,
    val technologyChange: Int,
    val ethicsChange: Int,
    val reputationChange: Int,
    val budgetChange: Int,
    val mentalHealthChange: Int,
    val resultText: String
)