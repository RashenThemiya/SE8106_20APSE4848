#!/usr/bin/env kotlin

val correct = 7
var guess = 0

while (guess != correct) {
    print("Guess a number between 1 and 10: ")
    guess = readLine()?.toIntOrNull() ?: 0

    if (guess != correct) {
        println("Wrong! Try again.")
    }
}

println("Correct!")