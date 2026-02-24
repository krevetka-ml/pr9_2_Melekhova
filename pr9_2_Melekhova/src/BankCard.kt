package payments

open class BankCard {
    var number: String = ""
    var balance: Int = 0
    var isBlocked: Boolean = false

    //Вывод информации о карте
    open fun PrintInfo() {
        println("Карта №$number, баланс: $balance руб.")
    }

    fun BlockCard() {
        isBlocked = true
        println("Карта №$number заблокирована")
    }

    //Пополнение карты
    fun Deposit(amount: Int): Int {
        balance += amount
        return balance
    }

    //Оплата картой
    fun Withdraw(amount: Int): Pair<Boolean, Int> {
        if (isBlocked) {
            println("   Ошибка: карта заблокирована")
            return Pair(false, balance)
        }
        if (balance >= amount) {
            balance -= amount
            return Pair(true, balance)
        }
        return Pair(false, balance)
    }
}