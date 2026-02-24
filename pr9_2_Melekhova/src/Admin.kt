package payments

class Admin {
    var name: String = ""

    //Вывод информации об администраторе
    fun PrintInfo() {
        println("Администратор: $name")
    }

    //Блокировка карты за превышение платежа
    fun BlockCardForOverspending(card: BankCard, paymentAmount: Int) {
        if (paymentAmount > card.balance + 10000) {
            card.BlockCard()
            println("Администратор $name заблокировал карту ${card.number} за превышение платежа")
        } else {
            println("Превышения нет, карта не блокируется")
        }
    }
}