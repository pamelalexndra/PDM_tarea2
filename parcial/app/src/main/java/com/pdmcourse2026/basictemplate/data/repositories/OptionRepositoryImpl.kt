package com.pdmcourse2026.basictemplate.data.repositories

import com.pdmcourse2026.basictemplate.data.database.dao.OptionDao
import com.pdmcourse2026.basictemplate.data.database.entities.*
import com.pdmcourse2026.basictemplate.model.Opcion
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class OptionRepositoryImpl(
    private val optionDao: OptionDao
) : OptionRepository {

    override fun getOptions(questionId: Int): Flow<List<Opcion>> {
        return optionDao.getOptionsForQuestion(questionId).map { entities ->
            entities.map { it.toModel() }
        }
    }

    override suspend fun voteOption(opcion: Opcion) {
        optionDao.updateOption(opcion.toEntity())
    }

    override suspend fun addOption(name: String, imageUrl: String, questionId: Int) {
        val opcion = Opcion(
            id = 0,
            name = name,
            imageUrl = imageUrl,
            votes = 0,
            questionId = questionId
        )
        optionDao.insertOption(opcion.toEntity())
    }
}