package com.example.testproject

import junit.framework.TestCase.assertEquals
import org.junit.Test

class ProcessadorTest {
    @Test
    fun processar_retornaFinalizado() {
        val processador = Processador()
        val resultado = processador.processar()
        assertEquals("Processamento concluído!", resultado)
    }
}