#!/usr/bin/env kotlin

val numbers = listOf(10, 45, 3, 99, 23)
var largest = numbers[0]

for (n in numbers) {
    if (n > largest) largest = n
}

println("Largest number: $largest")