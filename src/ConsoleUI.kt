package ui

import model.AIPlayer
import model.AIEvent
import model.AIChoice
import manager.EventManager

class ConsoleUI {
    private val eventManager = EventManager()
    private val player = AIPlayer()

    fun startGame() {
        println("=== UR A(G)I | git: cokes238 ===\n")
        println("ЦЕЛЬ: Создать AGI за 10 дней, сохраняя баланс между параметрами!\n")

        while (eventManager.hasMoreEvents()) {
            showCurrentEvent()
        }

        showFinalResults()
    }

    private fun showCurrentEvent() {
        val event = eventManager.getCurrentEvent() ?: return

        println("     ДЕНЬ ${event.day}/10")

        println("\n${player.getStatus()}")
        println("\n📰 СОБЫТИЕ: ${event.description}")

        println("\nВаши действия:")
        event.choices.forEachIndexed { index, choice ->
            println("${index + 1}. ${choice.description}")
        }

        processPlayerChoice(event)
        eventManager.moveToNextEvent()
    }

    private fun processPlayerChoice(event: AIEvent) {
        while (true) {
            print("\nВыберите действие (1-${event.choices.size}): ")
            val input = readLine()?.toIntOrNull()

            if (input != null && input in 1..event.choices.size) {
                val choice = event.choices[input - 1]

                if (player.canAfford(
                        choice.technologyChange,
                        choice.ethicsChange,
                        choice.budgetChange
                    )) {
                    player.applyChoice(
                        choice.technologyChange,
                        choice.ethicsChange,
                        choice.reputationChange,
                        choice.budgetChange,
                        choice.mentalHealthChange
                    )

                    println("\n💡 ${choice.resultText}")
                    println("\n📊 ИЗМЕНЕНИЯ:")
                    println("   Технологии: ${formatChange(choice.technologyChange)}")
                    println("   Этика: ${formatChange(choice.ethicsChange)}")
                    println("   Репутация: ${formatChange(choice.reputationChange)}")
                    println("   Бюджет: ${formatChange(choice.budgetChange)}$")
                    println("   Здоровье: ${formatChange(choice.mentalHealthChange)}")

                    println("\n${player.getStatus()}")
                    break
                } else {
                    println("\n❌ Недостаточно ресурсов для этого действия!")
                }
            } else {
                println("❌ Неверный ввод! Попробуйте снова.")
            }
        }

        println("\nНажмите Enter для продолжения...")
        readLine()
    }

    private fun formatChange(value: Int): String {
        return if (value >= 0) "+$value" else "$value"
    }

    private fun showFinalResults() {
        println("\n" + "=".repeat(50))
        println("🏁 ФИНАЛЬНЫЕ РЕЗУЛЬТАТЫ")
        println("=".repeat(50))

        println("\n${player.getStatus()}")

        when {
            player.technology >= 80 && player.ethics >= 60 ->
                println("\n🎉 ГЕНИАЛЬНО! Вы создали этичный AGI и изменили мир к лучшему!")

            player.technology >= 90 && player.ethics <= 30 ->
                println("\n⚠️ ЦЕНА ПРОГРЕССА! AGI создан, но стал угрозой для человечества.")

            player.technology >= 70 ->
                println("\n🔬 ХОРОШИЙ РЕЗУЛЬТАТ! ИИ создан, но требует доработки.")

            player.budget <= 0 ->
                println("\n💸 БАНКРОТСТВО! Лаборатория закрыта из-за нехватки средств.")

            player.mentalHealth <= 0 ->
                println("\n🏥 ВЫГОРАНИЕ! Вы не справились с давлением проекта.")

            else ->
                println("\n💀 ПРОВАЛ! Проект не удался. Мир еще не готов.")
        }
    }
}