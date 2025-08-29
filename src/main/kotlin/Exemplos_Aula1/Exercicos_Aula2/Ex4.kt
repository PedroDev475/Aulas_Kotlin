package Exemplos_Aula1.Exercicos_Aula2
//Compras e Contador de Likes
/*
fun main(){
  var contadorLikes = 0


   println("Postagem: 'Super Xandão salva o mundo'")
    println("Likes: $contadorLikes")

    contadorLikes++
    println("Alguem curtiu o seu post!: $contadorLikes ")

    contadorLikes++
    println("Mais um Like! Like : $contadorLikes ")

    contadorLikes++
    println("Outro Like!: $contadorLikes")


}*/
//Notificação de Mensagem
/*
fun main(){
    val NomeRemetente = "Claro"
    val Mensagem ="Mensagem"
    println(  " $Mensagem: \n Prezado cliente,sua Fatura está Atrasada.Se pagou desconsidere essa mensagem")
    println("Fatura:  $NomeRemetente")



}*/
//Itens no Carinho
fun main() {
    val itensCarrinho = mapOf(
        "Pão" to 10,
        "Feijão" to 8,
        "Farinha" to 12,
        "Carne Moida" to 25
    )

    for ((Item, Valor) in itensCarrinho) {
        println("Item: $Item,Preço: R$Valor")
    }

}




