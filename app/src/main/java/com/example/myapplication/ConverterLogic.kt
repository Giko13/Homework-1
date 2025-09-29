package com.example.myapplication
class ConverterLogic {

    // --- ინგლისური ლექსიკონი ---
    private val engUnits = arrayOf("", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine")
    private val engTeens = arrayOf("ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen")
    private val engTens = arrayOf("", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety")

    // --- ქართული ლექსიკონი ---
    private val geoUnits = arrayOf("", "ერთი", "ორი", "სამი", "ოთხი", "ხუთი", "ექვსი", "შვიდი", "რვა", "ცხრა",
        "ათი", "თერთმეტი", "თორმეტი", "ცამეტი", "თოთხმეტი", "თხუთმეტი",
        "თექვსმეტი", "ჩვიდმეტი", "თვრამეტი", "ცხრამეტი"
    )
    private val geoTwenties = arrayOf("", "ოც", "ორმოცდა", "სამოცდა", "ოთხმოცდა")
    private val geoHundreds = arrayOf("", "ას", "ორას", "სამას", "ოთხას", "ხუთას", "ექვსას", "შვიდას", "რვაას", "ცხრაას")


    fun convertNumber(number: Int, isEnglish: Boolean): String {
        if (number < 1 || number > 1000) return "შეყვანილი რიცხვი უნდა იყოს 1-დან 1000-მდე!"
        if (number == 1000) return if (isEnglish) "one thousand" else "ათასი"

        return if (isEnglish) convertEnglish(number).trim() else convertGeorgian(number).trim()
    }


    // --- ქართული ლოგიკა ---
    private fun convertGeorgian(n: Int): String {
        return when {
            n >= 100 -> {
                val hun = geoHundreds[n / 100]
                val rem = n % 100

                if (rem == 0) hun + "ი"

                else hun + convertGeorgian(rem)
            }
            n >= 20 -> {
                val tensWord = geoTwenties[n / 20]
                val rem = n % 20

                if (rem == 0) {
                    // 20, 40, 60, 80-ის დასასრულები
                    if (tensWord.endsWith("და")) tensWord.dropLast(2) + "ი"
                    else tensWord + "ი"
                }
                else if (n < 40) {
                    // 21-39 (ამათ სჭირდებათ "და")
                    if (rem < 10) geoTwenties[1] + "და" + geoUnits[rem]
                    else geoTwenties[1] + geoUnits[rem]
                }
                else {
                    // 41-99 (ლექსიკონი უკვე შეიცავს "და"-ს)
                    tensWord + geoUnits[rem]
                }
            }
            else -> geoUnits[n]
        }
    }


    // --- ინგლისური ლოგიკა ---
    private fun convertEnglish(number: Int): String {
        var text = ""
        var num = number

        if (num >= 100) {
            text += engUnits[num / 100] + " hundred"
            num %= 100
            if (num > 0) text += " and "
        }

        if (num > 0) {
            when {
                num < 10 -> text += engUnits[num]
                num < 20 -> text += engTeens[num - 10]
                else -> {
                    text += engTens[num / 10]
                    if (num % 10 > 0) text += " " + engUnits[num % 10]
                }
            }
        }
        return text
    }
}


