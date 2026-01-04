package com.example.thinkback.ui.theme

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import com.google.firebase.crashlytics.buildtools.reloc.com.google.common.reflect.TypeToken
import java.time.LocalDate

@Entity(tableName = "topics")
data class TopicEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val courseLink: String?,
    val notes: String?,
    val subject: String,
    val difficulty: String,
    val dateLearned: Long, // Stored as Epoch Day for Room compatibility
    val revisionDates: List<Long>
)

// Extension functions to map between Entity and Model
fun TopicEntity.toDomain() = TopicModel(
    id = id,
    title = title,
    courseLink = courseLink,
    notes = notes,
    subject = subject,
    difficulty = Difficulty.valueOf(difficulty),
    dateLearned = LocalDate.ofEpochDay(dateLearned)
)

fun TopicModel.toEntity() = TopicEntity(
    title = title,
    courseLink = courseLink,
    notes = notes,
    subject = subject,
    difficulty = difficulty.name,
    dateLearned = dateLearned.toEpochDay()
)
class Converters {
    @TypeConverter
    fun fromList(value: List<Long>): String = Gson().toJson(value)

    @TypeConverter
    fun toList(value: String): List<Long> {
        val listType = object : TypeToken<List<Long>>() {}.type
        return Gson().fromJson(value, listType)
    }
}