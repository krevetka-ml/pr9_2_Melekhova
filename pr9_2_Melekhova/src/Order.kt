package payments

class Order {
    var id: Int = 0
    var amount: Int = 0
    var description: String = ""
    var isPaid: Boolean = false

    //Вывод информации о заказе
    fun PrintInfo() {
        println("Заказ №$id: $description, сумма: $amount руб., статус: ${if (isPaid) "оплачен" else "не оплачен"}")
    }

    //Оплата заказа
    fun PayOrder(card: BankCard): Boolean {
        val (success, _) = card.Withdraw(amount)
        if (success) {
            isPaid = true
            println("Заказ №$id оплачен")
            return true
        }
        println("Ошибка оплаты заказа №$id")
        return false
    }
}