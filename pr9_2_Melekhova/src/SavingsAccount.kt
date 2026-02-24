package payments

class SavingsAccount : BankAccount() {
    var interestRate: Double = 0.0

    //Вывод информации о сберегательном счете
    override fun PrintInfo() {
        println("Сберсчет №$number, баланс: $balance руб., ставка: $interestRate%")
    }

    //Начисление процентов
    fun AddInterest(): Pair<Int, Int> {
        val interest = (balance * interestRate / 100).toInt()
        balance += interest
        return Pair(interest, balance)
    }
}