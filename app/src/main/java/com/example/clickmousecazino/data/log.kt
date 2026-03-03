package com.example.clickmousecazino.data

fun calculateLevel(clicks: Int): Int = when {
    clicks >= 10_000 -> 8
    clicks >= 7_500 -> 7
    clicks >= 5_000 -> 6
    clicks >= 2_500 -> 5
    clicks >= 1_000 -> 4
    clicks >= 500 -> 3
    clicks >= 100 -> 2
    else -> 1
}