package com.example.myapplication

fun gcd(a: Int, b: Int): Int {
    var result = 1
    val min = if (a < b) a else b

    for (i in 1..min) {
        if (a % i == 0 && b % i == 0) {
            result = i
        }
    }
    return result
}

fun hasDollarSymbol(text: String): Boolean {
    return text.contains('$')
}


fun recursiveFunction(number: Int): Int {
    if (number <= 0) {
        return 0
    }

    return if (number % 2 == 0) {
        number + recursiveFunction(number - 1)
    } else {
        recursiveFunction(number - 1)
    }
}

fun main() {
    val result = recursiveFunction(100)
    println("The sum of all even numbers up to 100 is: $result")
}


