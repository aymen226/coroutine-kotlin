import kotlinx.coroutines.*
suspend fun verifierDisponibilite(){
    delay(2000)
    println("Cette tâche prendra 2 secondes.")
}



suspend fun preparerCommande(){
    delay(5000)
    println("Cette tâche prendra 5 secondes")
}


suspend fun livrerRepas(){
    delay(3000)
    println("repas est livrer")

}


fun main(){

    runBlocking {
        println("debut du traitement de la commande\n")
        verifierDisponibilite()
        preparerCommande()
        launch (Dispatchers.IO){
            livrerRepas()
        }
        println(" toutes les etapes sont terminees")
    }
}
