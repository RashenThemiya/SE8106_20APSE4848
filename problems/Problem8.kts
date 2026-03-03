#!/usr/bin/env kotlin

val numbers = listOf(-3, 4, -1, 7, 2)
var sum = 0

for (n in numbers) {
    if (n > 0) sum += n
}

println("Sum of positive numbers: $sum")