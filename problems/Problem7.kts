#!/usr/bin/env kotlin

val number = 5
var fact = 1

for (i in 1..number) {
    fact *= i
}

println("Factorial of $number is $fact")