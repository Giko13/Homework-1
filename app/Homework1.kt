package com.example.myapplication

import java.util.Locale
import kotlin.math.abs

// 1. უსგ-ს საპოვნელი ფუნქცია კლასში
class MathFunctions {
    fun findGcd(a: Int, b: Int): Int {
        var x = a
        var y = b
        while (y != 0) {
            val temp = y
            y = x % y
            x = temp
        }
        return x
    }
}

// 2. უსჯ-ს საპოვნელი ფუნქცია კლასში
class LcmFunctions {
    // ეს ფუნქცია იყენებს findGcd-ს, რომელიც MathFunctions კლასშია
    fun findLcm(a: Int, b: Int): Int {
        if (a == 0 || b == 0) {
            return 0
        }
        val mathOps = MathFunctions()
        return abs(a * b) / mathOps.findGcd(a, b)
    }
}

// 3. სტრინგში '$' სიმბოლოს ძებნა
class StringFunctions {
    fun hasDollarSymbol(text: String): Boolean {
        return text.contains('$')
    }
}

// 4. რეკურსიული ფუნქცია ლუწი რიცხვების ჯამისთვის
class SumFunctions {
    fun recursiveSumOfEven(number: Int): Int {
        if (number <= 0) {
            return 0
        }
        return if (number % 2 == 0) {
            number + recursiveSumOfEven(number - 1)
        } else {
            recursiveSumOfEven(number - 1)
        }
    }
}

// 5. რიცხვის ჯერადობის შემოწმება
class DivisibilityChecker {
    fun isDivisibleBy(number: Int, divisor: Int): Boolean {
        if (divisor == 0) {
            return false // ნულზე გაყოფა შეუძლებელია
        }
        return number % divisor == 0
    }
}

// 6. პალინდრომის შემოწმება
class PalindromeChecker {
    fun isPalindrome(text: String): Boolean {
        val cleanText = text.replace(" ", "").lowercase(Locale.getDefault())
        return cleanText == cleanText.reversed()
    }
}

fun main() {
    // კლასების ობიექტების შექმნა
    val math = MathFunctions()
    val lcm = LcmFunctions()
    val stringOps = StringFunctions()
    val sumOps = SumFunctions()
    val divisibility = DivisibilityChecker()
    val palindrome = PalindromeChecker()

    // დავალებების გაშვება
    println("--- დავალება 1 (უსგ) ---")
    val gcdResult = math.findGcd(24, 18)
    println("24-ისა და 18-ის უსგ: $gcdResult")

    println("\n--- დავალება 2 (უსჯ) ---")
    val lcmResult = lcm.findLcm(12, 18)
    println("12-ისა და 18-ის უსჯ: $lcmResult")

    println("\n--- დავალება 3 ('$' სიმბოლო) ---")
    val text1 = "My price is $10"
    val text2 = "The product is great"
    println("ტექსტი '$text1' შეიცავს '$' სიმბოლოს? ${stringOps.hasDollarSymbol(text1)}")
    println("ტექსტი '$text2' შეიცავს '$' სიმბოლოს? ${stringOps.hasDollarSymbol(text2)}")

    println("\n--- დავალება 4 (რეკურსია) ---")
    val sumResult = sumOps.recursiveSumOfEven(100)
    println("100-მდე ლუწი რიცხვების ჯამი: $sumResult")

    println("\n--- დავალება 5 (გაყოფადობა) ---")
    val check1 = divisibility.isDivisibleBy(10220, 2201)
    println("10220 იყოფა 2201-ზე უნაშთოდ? $check1")
    val check2 = divisibility.isDivisibleBy(100, 20)
    println("100 იყოფა 20-ზე უნაშთოდ? $check2")

    println("\n--- დავალება 6 (პალინდრომი) ---")
    val word1 = "racecar"
    val word2 = "hello world"
    println("სიტყვა '$word1' პალინდრომია? ${palindrome.isPalindrome(word1)}")
    println("სიტყვა '$word2' პალინდრომია? ${palindrome.isPalindrome(word2)}")
}