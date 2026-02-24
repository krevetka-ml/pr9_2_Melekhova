package payments

class CreditCard : BankCard() {
    var creditLimit: Int = 0

    //Вывод информации о кредитной карте
    override fun PrintInfo() {
        println("Кред.карта №$number, баланс: $balance руб., лимит: $creditLimit руб.")
    }
}