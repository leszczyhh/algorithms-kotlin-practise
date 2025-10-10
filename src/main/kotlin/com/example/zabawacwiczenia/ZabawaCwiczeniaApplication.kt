package com.example.zabawacwiczenia

fun main() {

    Minionek(s = 1, f = 5)
}

open class Konstruktory(czapka: String){

    var zima: String = "zielona"

    constructor(czapka: String, zima: String): this(czapka){
        this.zima = zima
        println("pierwsza klasa")
    }

    init {
        println("to jest pierwszy init konstruktorów")
    }
}

class Minionek(ilosc: Int): Konstruktory("czapka minionka") {

    init {
        println("ten jest nad")
    }

    var cena: Double = 2.0
    constructor(cena: Double): this(2){
        this.cena = cena
        println("druga klasa, secondary pierwszy")
    }

    var s: Int = 1
    var f: Int = 3
    constructor(s: Int, f: Int): this(2.0) {
        this.s = s
        this.f = f
        println("druga klasa, secondary drugi")
    }

    init {
        println("ten jest pod")
    }

}
