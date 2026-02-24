package payments

open class BankAccount {
    var number: String = ""
    var balance: Int = 0
    var isActive: Boolean = true

    //Вывод информации о счете
    open fun PrintInfo() {
        println("Счет №$number, баланс: $balance руб.")
    }

    fun CancelAccount() {
        isActive = false
        println("Счет №$number аннулирован")
    }

    //Пополнение счета
    fun Deposit(amount: Int): Int {
        if (!isActive) {
            println("   Ошибка: счет аннулирован")
            return balance
        }
        balance += amount
        return balance
    }

    //Снятие денег со счета
    fun Withdraw(amount: Int): Pair<Boolean, Int> {
        if (!isActive) {
            println("   Ошибка: счет аннулирован")
            return Pair(false, balance)
        }
        if (balance >= amount) {
            balance -= amount
            return Pair(true, balance)
        }
        return Pair(false, balance)
    }
}
