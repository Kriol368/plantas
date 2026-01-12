package com.example.plantas.service

import com.example.plantas.model.Planta
import com.example.plantas.repository.PlantaFileRepository
import org.springframework.stereotype.Service

@Service
class PlantaService(
    private val repository: PlantaFileRepository
) {

    fun listarPlantas(): MutableList<Planta> = repository.findAll()

    fun buscarPorId(id_planta: Int): Planta? = repository.findAll().find { it.id_planta == id_planta }

    fun guardar(planta: Planta) {
        repository.save(planta)
    }

    fun borrar(id_planta: Int) {
        repository.deleteById(id_planta)
    }
}