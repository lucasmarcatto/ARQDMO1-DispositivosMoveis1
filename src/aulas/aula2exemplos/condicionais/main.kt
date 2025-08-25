package aulas.aula2exemplos.condicionais

fun main() {
    println("---Exercício 1---");
    println("Digite um número: ");
    val num = readLine()?.toIntOrNull() ?: 0
    println("O número $num é ${if (num % 2 == 0) "par" else "ímpar"}")

//    if (num == null){
//        println("O número não pode ser nulo.");
//    } else if (num % 2 == 0) {
//        println("O número $num é par");
//    } else {
//        println("O número $num é ímpar");
//    }

    //---
    println("\n---Exercício 2---");
    println("Digite o primeiro numero número: ")
    val num1 = readLine()?.toIntOrNull() ?: Int.MAX_VALUE

    println("Digite o segundo numero número: ")
    val num2 = readLine()?.toIntOrNull() ?: Int.MAX_VALUE

    println("Digite o terceiro numero número: ")
    val num3 = readLine()?.toIntOrNull() ?: Int.MAX_VALUE


    val menor =  if (num1 <= num2 && num1 <= num3){
        num1
    } else if (num2 < num1 && num2 < num3) {
        num2
    } else {
        num3
    }

    println("O número $menor é o maior dos três");

    //---
    println("\n---Exercício 2---");
    println("Digite o primeiro numero número: ")
    val numero1 = readLine()?.toIntOrNull() ?: Double.NaN

    println("Digite o segundo numero número: ")
    val numero2 = readLine()?.toIntOrNull() ?: Double.NaN

    println("Digite a operação (+, -, *, /)")
    val op = readLine()

//    val resultado = when (op){
//        "+" -> numero1 + numero2
//        "-" -> numero1 - numero2
//        "*" -> numero1 * numero2
//        "/" ->
//    }
}