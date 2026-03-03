#!/usr/bin/env kotlin

val text = "Hello Sabra"
var count = 0

for (ch in text.lowercase()) {
    if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
        count++
    }
}

println("Vowel count: $count")