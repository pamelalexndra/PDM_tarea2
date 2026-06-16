package com.pdmcourse2026.basictemplate.data.database.entities

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Relation
import com.pdmcourse2026.basictemplate.model.Question

@Entity(tableName = "questions")
data class QuestionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
)

data class QuestionWithOptions(
    @Embedded val question: QuestionEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "questionId"
    )
    val options: List<OptionEntity>
)

fun QuestionEntity.toModel(): Question {
    return Question(id = id, title = title, optionCount = 0)
}

fun Question.toEntity(): QuestionEntity {
    return QuestionEntity(id = id, title = title)
}

fun QuestionWithOptions.toModel(): Question {
    return Question(id = question.id, title = question.title, optionCount = options.size)
}