package com.example.myapplication

import kotlin.random.Random

fun main() {
    startProgram()
}

fun startProgram() {
    println("Program Started")

    print("Enter value for X: ")
    val xString = readLine().toString()

    print("Enter value for Y: ")
    val yString = readLine().toString()

    print("Enter operation type (/, *, %, !): ")
    val operationType = readLine().toString()

    val xNumbers = xString.filter { it.isDigit() }.toIntOrNull()
    val yNumbers = yString.filter { it.isDigit() }.toIntOrNull()

    val xValue = xNumbers ?: Random.nextInt(-127, 130)
    val yValue = yNumbers ?: Random.nextInt(-127, 130)

    val result: String
    val operationWord: String

    when (operationType) {
        "/" -> {
            result = (xValue.toDouble() / yValue.toDouble()).toString()
            operationWord = "Quotient"
        }
        "*" -> {
            result = (xValue * yValue).toString()
            operationWord = "Product"
        }
        "%" -> {
            result = (xValue % yValue).toString()
            operationWord = "Remainder"
        }
        "!" -> {
            result = "Factorial is complex. Result: $xValue / $yValue"
            operationWord = "Factorial"
        }
        else -> {
            result = "Error"
            operationWord = "Invalid operation"
        }
    }

    println("X and Y's $operationWord is: $result")

    print("Would you like to restart the program? (Yes/No): ")
    val answer = readLine().toString()

    if (answer.lowercase() == "yes") {
        startProgram()
    } else {
        println("Program terminated.")
    }
}