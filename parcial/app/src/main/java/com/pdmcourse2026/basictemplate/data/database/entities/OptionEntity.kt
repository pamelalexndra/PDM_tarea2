package com.pdmcourse2026.basictemplate.data.database.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.pdmcourse2026.basictemplate.model.Opcion

@Entity(
    tableName = "options",
    foreignKeys = [
        ForeignKey(
            entity = QuestionEntity::class,
            parentColumns = ["id"],
            childColumns = ["questionId"],
            onDelete = ForeignKey.CASCADE // Si se borra la pregunta, se borran sus opciones
        )
    ],
    indices = [Index("questionId")]
)
data class OptionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val imageUrl: String,
    val votes: Int,
    val questionId: Int
)

fun OptionEntity.toModel(): Opcion {
    return Opcion(id = id, name = name, imageUrl = imageUrl, votes = votes, questionId = questionId)
}

fun Opcion.toEntity(): OptionEntity {
    return OptionEntity(id = id, name = name, imageUrl = imageUrl, votes = votes, questionId = questionId)
}