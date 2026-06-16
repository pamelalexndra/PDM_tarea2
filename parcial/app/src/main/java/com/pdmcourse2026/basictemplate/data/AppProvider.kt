package com.pdmcourse2026.basictemplate.data

import android.content.Context
import com.pdmcourse2026.basictemplate.data.database.AppDatabase
import com.pdmcourse2026.basictemplate.data.repositories.OptionRepository
import com.pdmcourse2026.basictemplate.data.repositories.OptionRepositoryImpl
import com.pdmcourse2026.basictemplate.data.repositories.QuestionRepository
import com.pdmcourse2026.basictemplate.data.repositories.QuestionRepositoryImpl

class AppProvider(context: Context) {

    private val appDatabase = AppDatabase.getDatabase(context)

    private val questionDao = appDatabase.questionDao()
    private val optionDao = appDatabase.optionDao()

    private val questionRepository: QuestionRepository = QuestionRepositoryImpl(questionDao)
    private val optionRepository: OptionRepository = OptionRepositoryImpl(optionDao)

    fun provideQuestionRepository(): QuestionRepository = questionRepository
    fun provideOptionRepository(): OptionRepository = optionRepository
}