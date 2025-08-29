package Exemplos_Aula1.Exercicos_Aula2
//Calculadora de IMC
fun main(){
    println("Digite seu peso  ( em KG): ")
    val  peso = readLine()?.toDoubleOrNull()

    println("Digite sua altura  ( em metros): ")
    val altura = readLine()?.toDoubleOrNull()

    if (peso != null &&  altura != null && altura > 0  ) {
        val imc = peso / (altura * altura)
        println("Seu IMC é: %.2f".format(imc))
    }else{
        println("Erro! A numeração correta é Peso(kG)20 e Altura(M)1.20 ou 120  ")
    }

}
