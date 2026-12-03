package com.example.mystudyapp.data.seed

import com.example.mystudyapp.data.model.Listening
import com.example.mystudyapp.data.model.Vocabulary

fun buildListeningsFromVocab(
    vocabularies: List<Vocabulary>,
    idPrefix: String,
    difficulty: String
): List<Listening> = vocabularies.map { v ->
    Listening(
        id = "${idPrefix}_${v.lessonId}_${v.order}",
        lessonId = v.lessonId,
        title = v.word,
        titleVi = v.meaningVi ?: v.meaning,
        audioUrl = "",
        transcript = v.example,
        transcriptVi = v.exampleVi ?: v.translation,
        difficulty = difficulty,
        order = v.order
    )
}
