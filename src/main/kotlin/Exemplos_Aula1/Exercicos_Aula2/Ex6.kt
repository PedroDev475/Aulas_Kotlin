package Exemplos_Aula1.Exercicos_Aula2
//Calculadora De Gorjeta Simples
fun main(){
    val ValorDaConta = 100
    val PorcentagemGorjeta = 12

    val ValorGorjeta = ValorDaConta  * (PorcentagemGorjeta / 100.0)
    println("A gorjeta é: R$ %.2f.".format(ValorGorjeta))

}
