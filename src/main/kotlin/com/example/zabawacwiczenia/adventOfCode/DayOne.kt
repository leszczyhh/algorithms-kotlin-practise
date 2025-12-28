package com.example.zabawacwiczenia.adventOfCode

import java.io.File

fun dayOnePartOne() {
    /*
1. DONE wczytaj plik tekstowy linia po linii jako mapa
2. dla każdej linii sprawdź czy klucz to L czy R
3. Jeśli L to odejmij, jeśli R to dodaj: if (key == "L") x - value
4. when (value == 99 && key == R) value + 1 = 0
5. when (value == 0 && key == L) value - 1 = 99
6. count how many times value went through 0
7. print the result
 */
    val input = File("src/main/kotlin/com/example/zabawacwiczenia/input").readLines().map { direction ->
        val key = direction.take(1)
        val value = direction.drop(1)
        Pair(key, value.toInt())
    }

    var position = 50
    var zeroCount = 0

    for ((direction, value) in input) {
        when (direction) {
            "R" -> position += value
            "L" -> position -= value
        }

        if (position > 99) {
            position %= 100
        } else if (position < 0) {
            position = ((position % 100) + 100) % 100
        }

        if (position == 0) {
            zeroCount++
        }
    }

    println("Final position: $position")
    println("Position 0: $zeroCount")
}

fun dayOnePartTwo() {

    val input = File("src/main/kotlin/com/example/zabawacwiczenia/input").readLines().map { direction ->
        val key = direction.take(1)
        val value = direction.drop(1)
        Pair(key, value.toInt())
    }

    var position = 50
    var zeroCount = 0

    for ((direction, value) in input) {

        for (i in 0..<value) {

            when (direction) {
                "R" -> position += 1
                "L" -> position -= 1
            }
            if (position > 99) {
                position %= 100
            } else if (position < 0) {
                position = ((position % 100) + 100) % 100
            }
            if (position == 0) zeroCount++
        }
    }
    println(zeroCount)
}

//fun partOneReactive(){
//    val inputFlux: Flux<Pair<String, Int>> =
//        Flux.using(
//            { Files.lines(Path.of("src/main/kotlin/com/example/zabawacwiczenia/input")) },
//            { lines ->
//                Flux.fromStream(lines)
//                    .map { line ->
//                        val key = line.take(1)
//                        val value = line.drop(1).toInt()
//                        key to value
//                    }
//            },
//            { it.close() }
//        )
//
//    var position = 50
//    var zeroCount = 0
//
//    inputFlux.collectList().doOnEach { (direction, value) ->
//        when (direction) {
//            "R" -> position += value
//            "L" -> position -= value
//        }
//
//        if (position > 99) {
//            position %= 100
//        } else if (position < 0) {
//            position = ((position % 100) + 100) % 100
//        }
//
//        if (position == 0) {
//            zeroCount++
//        }
//    }
//    println(zeroCount)
//    //block na kocu ifów
//}

fun partTwoReactive() {
}
//przygotuj plik gdzie będziesz spisywać notatki dla siebie z tego co robisz (gdzie miałam problem i czemu etc)
//zasymuluj przejście przez zadanie 2