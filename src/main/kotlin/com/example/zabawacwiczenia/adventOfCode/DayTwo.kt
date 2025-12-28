package com.example.zabawacwiczenia.adventOfCode

import java.io.File

class DayTwo {

    val input = File("src/main/kotlin/com/example/zabawacwiczenia/input2").readLines()
    var sum: Long = 0

    fun getRanges(inputList: List<String>): List<LongRange> {
        val list = inputList[0].split(',')
        val afterSplit = list.map { it.split("-") }

        return afterSplit.map { it[0].toLong()..it[1].toLong() }
    }

    fun hasEvenPattern(id: Long): Boolean {
        val idString = id.toString()
        val length = idString.length

        if (length % 2 != 0) return false

        val mid = length / 2
        val firstPart = idString.substring(0, mid)
        val secondPart = idString.substring(mid)

        return firstPart == secondPart
    }

    fun checkForEvenPattern(): Long {
        val ranges = getRanges(input)

        for (range in ranges) {

            for (id in range) {
                if (hasEvenPattern(id)) {
                    sum += id
                }
            }
        }
        println("This is solution for the first part day two using multiple functions: $sum")
        return sum
    }

    fun hasValidPatternLength(id: Long): Boolean {
        val idLength = id.toString().length
        if (idLength < 2) return false

        return (1..idLength / 2).any { k ->
            idLength % k == 0
        }
    }

    fun hasRepeatedValues(id: Long): Boolean {
        val stringId = id.toString()
        val idLength = stringId.length

        return (1..idLength / 2).any { k ->
            val pattern = stringId.substring(0, k)
            val repeatedPattern = pattern.repeat(idLength / pattern.length)
            repeatedPattern == stringId
        }
    }

    fun sumMatchedIds() {
        val ranges = getRanges(input)
        for (range in ranges) {

            for (id in range) {
                if (hasValidPatternLength(id) && hasRepeatedValues(id)) {
                    sum += id
                }
            }
        }
        println(sum)
    }
//27469417404

    fun partOne() {
            /*
    +wczytaj plik
    +rozbij na zakresy
    +Dla każdego zakresu wyciągnij start i end
    iteruj po wszystkich id w zakresie
    sprawdz czy id ma parzystą ilość znaków - podziel długość nie wartość
    zamien na string
    podziel każde id na pół (ciąg znaków nie int)
    sprawdź dwie połówki (porównanie),
    zapisz tylko te, które się będą true
    suma wszystkich duplikatów (nie count tylko suma)
    [jeśli identyczne → dodaj ID do sumy]
     */
            var sum: Long = 0
            val list = input[0].split(',')
            val afterSplit = list.map { it.split("-") }

            for (i in afterSplit) {
                val range = i[0].toLong()..i[1].toLong()
                for (id in range) {
                    val idString = id.toString()
                    val length = idString.length
                    if (length % 2 == 0) {
                        val firstPart = idString.substring(0, length / 2)
                        val secondPart = idString.substring(length / 2, length)
                        if (firstPart == secondPart) {
                            sum += id
                        }
                    }
                }
            }
            println("This is solution for the first part day two using one function: $sum")
        }

            // Implement part two logic
//            k * m = N
//            długość ID = N
//            długość sekwencji = k
//            sekwencja powtarza się m razy

}