fun main() {
    val maxMonthLimit = 600_000
    val maxWeekLimit = 150_000

    val totalMonthAmount = 0
    val totalWeekAmount = 0

    val amount = 150_000
    val cardType = "mastercard"

    when {
        amount + totalWeekAmount > maxWeekLimit -> println("Превышен недельный лимит перевода!")
        amount + totalMonthAmount > maxMonthLimit -> println("Превышен месячный лимит перевода!")
        else -> {
            val commission = calcCommission(amount, cardType, totalMonthAmount)
            println("Комиссия за перевод составит: $commission руб.")
        }
    }
}

fun calcCommission(amount: Int, cardType: String, totalMonthAmount: Int) = when (cardType) {
    "mastercard" -> calcMastercardCommission(amount, totalMonthAmount)
    "visa" -> calcVisaCommission(amount)
    else -> 0.0
}

fun calcVisaCommission(amount: Int): Double {
    val commissionPercent = 0.75
    val minCommission = 35.0

    val commission = amount * commissionPercent / 100
    return if (commission < minCommission) minCommission else commission
}

fun calcMastercardCommission(amount: Int, totalMonthAmount: Int): Double {
    val commissionPercent = 0.6
    val requiredCommission = 20
    val maxMonthLimit = 75_000

    val limitExcess = (totalMonthAmount + amount - maxMonthLimit).coerceAtMost(amount)

    return if (limitExcess > 0) limitExcess * commissionPercent / 100 + requiredCommission else 0.0
}