package model

class AIPlayer {
    var technology: Int = 25
    var ethics: Int = 75
    var reputation: Int = 100
    var budget: Int = 1_000_000
    var mentalHealth: Int = 80

    fun canAfford(techChange: Int, ethicsChange: Int, budgetChange: Int): Boolean {
        return (technology + techChange >= 0) &&
                (ethics + ethicsChange >= 0) &&
                (budget + budgetChange >= 0) &&
                (mentalHealth >= 0)
    }

    fun applyChoice(techChange: Int, ethicsChange: Int, repChange: Int, budgetChange: Int, mentalChange: Int) {
        technology += techChange
        ethics += ethicsChange
        reputation += repChange
        budget += budgetChange
        mentalHealth += mentalChange



        technology = technology.coerceIn(0, 100)
        ethics = ethics.coerceIn(0, 100)
        reputation = reputation.coerceIn(0, 100)
        mentalHealth = mentalHealth.coerceIn(0, 100)
    }

    fun getStatus(): String {
        return """
            🧪 Технологии: $technology%
            ⚖️ Этика: $ethics%
            🌟 Репутация: $reputation%
            💰 Бюджет: $$$budget
            🧠 Здоровье: $mentalHealth%
        """.trimIndent()
    }
}