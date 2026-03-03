#!/usr/bin/env kotlin

val numbers = listOf(1, 2, 2, 3, 4, 4, 5)
val unique = mutableListOf<Int>()

for (n in numbers) {
    if (!unique.contains(n)) unique.add(n)
}

println("Without duplicates: $unique")