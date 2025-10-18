package ru.netology

import kotlin.math.roundToInt

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    /**
     * Мы решили мотивировать пользователей покупать больше музыки
     * с помощью скидки:
     * чем большую сумму потратит пользователь,
     * тем большую скидку он получит.
     *
     * Условия акции
     * Если сумма покупки:
     * от 0 до 1 000 рублей — скидка не предоставляется
     * от 1 001 до 10 000 рублей — скидка составит 100 рублей (как в лекции)
     * от 10 001 рубля и выше — скидка составит 5% от суммы.
     * Все цены указаны в рублях.
     *
     * Те, кто приобретает музыку ежемесячно,
     * попадают в отдельную категорию — постоянные покупатели.
     * После стандартной скидки к получившейся сумме
     * применяется дополнительная — ещё 1% сверху.
     *
     * Например, стоимость покупки — 15 000 рублей.
     * Так как она составляет больше 10 001 рубля, применится скидка 5%.
     * Стоимость покупки с учётом скидки составит:
     *
     * 15 000 * 0,95 = 14 250 руб.
     *
     * Если клиент является постоянным покупателем,
     * то он получит дополнительную скидку в 1%:
     *
     * 14 250 * (100 - 0,01) = 14 108 руб. (округляем 14 107,5 до целых).
     *
     * Напишите программу, которая будет выводить в консоль
     * итоговую стоимость покупки после применения скидок
     * в зависимости от статуса покупателя (обычный или постоянный).
     *
     * Подумайте, как вы будете хранить информацию о постоянных покупателях.
     *
     * Подсказка
     * Итог: у вас должен быть репозиторий на GitHub,
     * в котором будет ваш Gradle-проект.
     */

    val regularCustomer: Boolean = true
    val purchaseAmount: Int = 15_000
    val additionalDiscountPercent: Int = if (regularCustomer) 1 else 0
    var result: Double = 0.0
    if (purchaseAmount > 0 && purchaseAmount <= 1_000) {
        result = purchaseAmount.toDouble()   // нет скидки
    } else if (purchaseAmount > 1000 && purchaseAmount <= 10_000) {
        result = (purchaseAmount - 100).toDouble() // вычитаем скидку в 100 рублей
    } else if (purchaseAmount > 10_000) {
        val discountPercent: Int = 5
        result = ((purchaseAmount - (purchaseAmount * discountPercent) / 100)).toDouble()
    }
    if (additionalDiscountPercent != 0) {
        result -= (result * additionalDiscountPercent) / 100
    }
    println(result)
    println(result.roundToInt())
}