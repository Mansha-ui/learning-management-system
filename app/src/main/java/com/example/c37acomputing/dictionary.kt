package com.example.c37acomputing
fun main() {
    val Newdictionary = mapOf(
        "serene" to "Very calm and peaceful",
        "Alacrity" to "Eagerness or cheerfulness.",
        "Fatuous" to "Silly and unintelligent",
        "Eloquent" to "Fluent and persuasive in speaking or writing"
    )
    println("enter the word");
    val input: String = readln().lowercase();
    if (Newdictionary.containsKey(input)) {
        println("the meaning of the word is ${Newdictionary[input]}");
    }
    else{
        println("the word doesnt exist in the dictionary");
    }
}
