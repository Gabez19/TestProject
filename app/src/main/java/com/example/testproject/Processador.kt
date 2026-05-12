package com.example.testproject

class Processador {
    fun processar(): String {
        Thread.sleep(5000)
        return "Processamento concluído!"
    }
}