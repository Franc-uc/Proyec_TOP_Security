package com.example.proyec_top

import com.example.proyec_top.model.EstadoIncidencia
import com.example.proyec_top.model.IncidenciaSeguridad
import com.example.proyec_top.model.NivelPrioridad
import com.example.proyec_top.repository.TopSecurityRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    // Prueba 1: Valida las reglas iniciales de una incidencia nueva en el modelo
    @Test
    fun nuevaIncidencia_tieneValoresPorDefectoCorrectos() {
        val incidencia = IncidenciaSeguridad(
            id = "SJ-TEST-01",
            categoria = "Luminaria apagada",
            sectorReferencial = "Sector simulado 01",
            descripcion = "Poste sin luz en la esquina.",
            fechaIngreso = "03/12 22:00"
        )

        assertEquals(EstadoIncidencia.INGRESADO, incidencia.estado)
        assertEquals(NivelPrioridad.POR_EVALUAR, incidencia.prioridad)
        assertEquals("Sin asignar", incidencia.unidadAsignada)
        assertTrue(incidencia.trazabilidad.isEmpty())
    }

    // Prueba 2: Valida que el formateador de fechas del Repository devuelva "dd/MM HH:mm"
    @Test
    fun formatearFecha_retornaFormatoDiaMesHoraMinuto() {
        val fechaFormateada = TopSecurityRepository.formatearFecha(1700000000000L)
        val patronEsperado = Regex("""^\d{2}/\d{2} \d{2}:\d{2}$""")

        assertTrue(
            "El formato esperado es dd/MM HH:mm, pero llegó: $fechaFormateada",
            patronEsperado.matches(fechaFormateada)
        )
    }
}
