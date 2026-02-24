package payments

import payments.BankAccount as Account
import payments.BankCard as Card
import payments.SavingsAccount as Savings
import payments.CreditCard as Credit

fun main() {
    try {
        val accounts = Array(3) { Account() }
        val cards = Array(3) { Card() }
        val savings = Savings()
        val credit = Credit()
        val orders = Array(2) { Order() }
        val admin = Admin()

        println("\nВвод данных счетов (3 шт)")
        for (i in 0..2) {
            println("Введите данные для счета ${i + 1}:")

            print("Номер счета: ")
            accounts[i].number = readln()

            print("Баланс: ")
            accounts[i].balance = readln().toInt()
        }

        println("\nВвод данных карт (3 шт)")
        for (i in 0..2) {
            println("Введите данные для карты ${i + 1}:")

            print("Номер карты: ")
            cards[i].number = readln()

            print("Баланс: ")
            cards[i].balance = readln().toInt()
        }

        println("\nВвод данных сберсчета")
        print("Номер счета: ")
        savings.number = readln()

        print("Баланс: ")
        savings.balance = readln().toInt()

        print("Процентная ставка: ")
        savings.interestRate = readln().toDouble()

        println("\nВвод данных кредитной карты")
        print("Номер карты: ")
        credit.number = readln()

        print("Баланс: ")
        credit.balance = readln().toInt()

        print("Кредитный лимит: ")
        credit.creditLimit = readln().toInt()

        println("\nВвод данных заказов (2 шт)")
        for (i in 0..1) {
            println("Введите данные для заказа ${i + 1}:")
            print("Номер заказа: ")
            orders[i].id = readln().toInt()
            print("  Описание: ")
            orders[i].description = readln()
            print("  Сумма: ")
            orders[i].amount = readln().toInt()
        }

        println("\nВвод данных администратора")
        print("Имя администратора: ")
        admin.name = readln()

        println("\nЗаказы")
        for (i in 0..1) {
            orders[i].PrintInfo()
        }
        println("\nАдминистратор")
        admin.PrintInfo()

        println("\nСчета")
        for (i in 0..2) {
            print("Счет ${i + 1}: ")
            accounts[i].PrintInfo()
        }

        println("\nКарты")
        for (i in 0..2) {
            print("Карта ${i + 1}: ")
            cards[i].PrintInfo()
        }

        println("\nСберсчет")
        savings.PrintInfo()

        println("\nКредитная карта")
        credit.PrintInfo()

        var choice: Int
        do {
            println("\nВыберите операцию:")
            println("1.Пополнение счета")
            println("2.Снятие со счета")
            println("3.Оплата картой")
            println("4.Начисление процентов на сберсчет")
            println("5.Пополнение карты")
            println("6. Оплатить заказ")
            println("7. Перевести на другой счет")
            println("8. Заблокировать карту (клиент)")
            println("9. Аннулировать счет")
            println("10. Заблокировать карту за превышение (админ)")
            println("11. Показать все заказы")
            println("0.Выход")
            print("Ваш выбор: ")

            choice = readln().toInt()

            when (choice) {
                1 -> {
                    println("\nПополнение счета")
                    print("Какой счет пополнить (1, 2 или 3)? ")
                    val accountIndex = readln().toInt() - 1
                    print("Введите сумму пополнения: ")
                    val depositAmount = readln().toInt()

                    val newBalance = accounts[accountIndex].Deposit(depositAmount)
                    println("Счет ${accountIndex + 1} пополнен. Новый баланс: $newBalance руб.")
                    accounts[accountIndex].PrintInfo()
                }
                2 -> {
                    println("\nСнятие со счета")
                    print("С какого счета снять (1, 2 или 3)? ")
                    val withdrawAccountIndex = readln().toInt() - 1
                    print("Введите сумму снятия: ")
                    val withdrawAmount = readln().toInt()

                    val (result1, balanceAfter1) = accounts[withdrawAccountIndex].Withdraw(withdrawAmount)
                    if (result1) {
                        println("Списание прошло успешно. Новый баланс: $balanceAfter1 руб.")
                    } else {
                        println("Недостаточно средств. Текущий баланс: $balanceAfter1 руб.")
                    }
                    accounts[withdrawAccountIndex].PrintInfo()
                }
                3 -> {
                    println("\nОплата картой")
                    print("Какой картой оплатить (1, 2 или 3)? ")
                    val cardIndex = readln().toInt() - 1
                    print("Введите сумму платежа: ")
                    val payAmount = readln().toInt()

                    val (result2, balanceAfter2) = cards[cardIndex].Withdraw(payAmount)
                    if (result2) {
                        println("Оплата прошла успешно. Новый баланс карты: $balanceAfter2 руб.")
                    } else {
                        println("Недостаточно средств. Текущий баланс: $balanceAfter2 руб.")
                    }
                    cards[cardIndex].PrintInfo()
                }
                4 -> {
                    println("\nНачисление процентов на сберсчет")
                    val (interest, newSavingsBalance) = savings.AddInterest()
                    println("Начислено процентов: $interest руб.")
                    println("Новый баланс сберсчета: $newSavingsBalance руб.")
                    savings.PrintInfo()
                }
                5 -> {
                    println("\nПополнение карты")
                    print("Какую карту пополнить (1, 2 или 3)? ")
                    val depositCardIndex = readln().toInt() - 1
                    print("Введите сумму пополнения: ")
                    val cardDepositAmount = readln().toInt()

                    val newCardBalance = cards[depositCardIndex].Deposit(cardDepositAmount)
                    println("Карта ${depositCardIndex + 1} пополнена. Новый баланс: $newCardBalance руб.")
                    cards[depositCardIndex].PrintInfo()
                }
                6 -> {
                    println("\nОплата заказа")
                    print("Какой заказ оплатить (1 или 2)? ")
                    val orderIndex = readln().toInt() - 1
                    print("Какой картой оплатить (1, 2 или 3)? ")
                    val cardIndex = readln().toInt() - 1

                    orders[orderIndex].PayOrder(cards[cardIndex])
                }
                7 -> {
                    println("\nПеревод на другой счет")
                    print("С какого счета перевести (1, 2 или 3)? ")
                    val fromIndex = readln().toInt() - 1
                    print("На какой счет перевести (1, 2 или 3)? ")
                    val toIndex = readln().toInt() - 1
                    print("Сумма перевода: ")
                    val transferAmount = readln().toInt()

                    val (success, _) = accounts[fromIndex].Withdraw(transferAmount)
                    if (success) {
                        accounts[toIndex].Deposit(transferAmount)
                        println("Перевод выполнен. Новый баланс счета ${fromIndex + 1}: ${accounts[fromIndex].balance} руб.")
                        println("Новый баланс счета ${toIndex + 1}: ${accounts[toIndex].balance} руб.")
                    }
                }
                8 -> {
                    println("\nБлокировка карты (клиент)")
                    print("Какую карту заблокировать (1, 2 или 3)? ")
                    val cardIndex = readln().toInt() - 1

                    cards[cardIndex].BlockCard()
                }
                9 -> {
                    println("\nАннулирование счета")
                    print("Какой счет аннулировать (1, 2 или 3)? ")
                    val accountIndex = readln().toInt() - 1

                    accounts[accountIndex].CancelAccount()
                }
                10 -> {
                    println("\nБлокировка карты за превышение (админ)")
                    print("Какую карту проверить (1, 2 или 3)? ")
                    val cardIndex = readln().toInt() - 1
                    print("Сумма платежа для проверки: ")
                    val paymentAmount = readln().toInt()

                    admin.BlockCardForOverspending(cards[cardIndex], paymentAmount)
                }
                11 -> {
                    println("\nВсе заказы")
                    for (i in 0..1) {
                        orders[i].PrintInfo()
                    }
                }
                0 -> {
                    println("\nВыход из программы")
                }
                else -> {
                    println("Неверный выбор. Попробуйте снова.")
                }
            }
        }
        while (choice != 0)
    }
    catch (e: NumberFormatException) {
        println("Неверный формат данных")
    }
}
