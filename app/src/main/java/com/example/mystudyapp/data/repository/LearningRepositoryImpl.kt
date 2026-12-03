package com.example.mystudyapp.data.repository

import com.example.mystudyapp.data.mapper.asFlow
import com.example.mystudyapp.data.mapper.toGrammar
import com.example.mystudyapp.data.mapper.toLesson
import com.example.mystudyapp.data.mapper.toLevel
import com.example.mystudyapp.data.mapper.toListening
import com.example.mystudyapp.data.mapper.toPronunciation
import com.example.mystudyapp.data.mapper.toQuiz
import com.example.mystudyapp.data.mapper.toUnitModel
import com.example.mystudyapp.data.mapper.toVocabulary
import com.example.mystudyapp.data.model.Grammar
import com.example.mystudyapp.data.model.LearningProgram
import com.example.mystudyapp.data.model.Lesson
import com.example.mystudyapp.data.model.Level
import com.example.mystudyapp.data.model.Listening
import com.example.mystudyapp.data.model.Pronunciation
import com.example.mystudyapp.data.model.Quiz
import com.example.mystudyapp.data.model.Unit
import com.example.mystudyapp.data.model.Vocabulary
import com.example.mystudyapp.data.seed.CurriculumRegistry
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map

class LearningRepositoryImpl(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) : LearningRepository {

    override fun getPrograms(): Flow<Result<List<LearningProgram>>> {
        return flowOf(Result.success(CurriculumRegistry.programs))
    }

    override fun getProgram(programId: String): Flow<Result<LearningProgram?>> {
        return flowOf(Result.success(CurriculumRegistry.getProgram(programId)))
    }

    override fun getLevelsByProgram(programId: String): Flow<Result<List<Level>>> {
        if (programId.isBlank()) return flowOf(Result.success(emptyList()))
        val seedLevels = CurriculumRegistry.getLevelsByProgram(programId)

        return firestore.collection("levels")
            .whereEqualTo("programId", programId)
            .asFlow { it.toLevel() }
            .map { result ->
                val list = result.getOrElse { emptyList() }
                val combined = (list + seedLevels).distinctBy { it.id }.sortedBy { it.order }
                Result.success(combined)
            }
    }

    override fun getLevels(): Flow<Result<List<Level>>> {
        val seedLevels = CurriculumRegistry.levels

        return firestore.collection("levels")
            .asFlow { it.toLevel() }
            .map { result ->
                val list = result.getOrElse { emptyList() }
                val combined = (list + seedLevels).distinctBy { it.id }.sortedBy { it.order }
                Result.success(combined)
            }
    }

    override fun getLevel(levelId: String): Flow<Result<Level?>> {
        if (levelId.isBlank()) return flowOf(Result.success(null))
        val seedLevel = CurriculumRegistry.getLevel(levelId)

        return firestore.collection("levels")
            .document(levelId)
            .asFlow { it.toLevel() }
            .map { result ->
                val level = result.getOrNull() ?: seedLevel
                Result.success(level)
            }
    }

    override fun getUnitsByLevel(levelId: String): Flow<Result<List<Unit>>> {
        if (levelId.isBlank()) return flowOf(Result.success(emptyList()))
        val seedUnits = CurriculumRegistry.getUnitsByLevel(levelId)

        return firestore.collection("units")
            .whereEqualTo("levelId", levelId)
            .asFlow { it.toUnitModel() }
            .map { result ->
                val list = result.getOrElse { emptyList() }
                val combined = (list + seedUnits).distinctBy { it.id }.sortedBy { it.order }
                Result.success(combined)
            }
    }

    override fun getUnit(unitId: String): Flow<Result<Unit?>> {
        if (unitId.isBlank()) return flowOf(Result.success(null))
        val seedUnit = CurriculumRegistry.getUnit(unitId)

        return firestore.collection("units")
            .document(unitId)
            .asFlow { it.toUnitModel() }
            .map { result ->
                val unit = result.getOrNull() ?: seedUnit
                Result.success(unit)
            }
    }

    override fun getLessonsByUnit(unitId: String): Flow<Result<List<Lesson>>> {
        if (unitId.isBlank()) return flowOf(Result.success(emptyList()))
        val seedLessons = CurriculumRegistry.getLessonsByUnit(unitId)

        return firestore.collection("lessons")
            .whereEqualTo("unitId", unitId)
            .asFlow { it.toLesson() }
            .map { result ->
                val list = result.getOrElse { emptyList() }
                val combined = (list + seedLessons).distinctBy { it.id }.sortedBy { it.order }
                Result.success(combined)
            }
    }

    override fun getLesson(lessonId: String): Flow<Result<Lesson?>> {
        if (lessonId.isBlank()) return flowOf(Result.success(null))
        val seedLesson = CurriculumRegistry.getLesson(lessonId)

        return firestore.collection("lessons")
            .document(lessonId)
            .asFlow { it.toLesson() }
            .map { result ->
                val lesson = result.getOrNull() ?: seedLesson
                Result.success(lesson)
            }
    }

    override fun getVocabularyByLesson(lessonId: String): Flow<Result<List<Vocabulary>>> {
        if (lessonId.isBlank()) return flowOf(Result.success(emptyList()))
        val seedVocabs = CurriculumRegistry.getVocabularyByLesson(lessonId)

        return firestore.collection("vocabulary")
            .whereEqualTo("lessonId", lessonId)
            .asFlow { it.toVocabulary() }
            .map { result ->
                val list = result.getOrElse { emptyList() }
                val combined = (list + seedVocabs).distinctBy { it.id }.sortedBy { it.order }
                Result.success(combined)
            }
    }

    override fun getGrammarByLesson(lessonId: String): Flow<Result<List<Grammar>>> {
        if (lessonId.isBlank()) return flowOf(Result.success(emptyList()))
        val seedGrammars = CurriculumRegistry.getGrammarByLesson(lessonId)

        return firestore.collection("grammar")
            .whereEqualTo("lessonId", lessonId)
            .asFlow { it.toGrammar() }
            .map { result ->
                val list = result.getOrElse { emptyList() }
                val combined = (list + seedGrammars).distinctBy { it.id }.sortedBy { it.order }
                Result.success(combined)
            }
    }

    override fun getListeningByLesson(lessonId: String): Flow<Result<List<Listening>>> {
        if (lessonId.isBlank()) return flowOf(Result.success(emptyList()))
        val seedListenings = CurriculumRegistry.getListeningByLesson(lessonId)

        return firestore.collection("listening")
            .whereEqualTo("lessonId", lessonId)
            .asFlow { it.toListening() }
            .map { result ->
                val list = result.getOrElse { emptyList() }
                val combined = (list + seedListenings).distinctBy { it.id }.sortedBy { it.order }
                Result.success(combined)
            }
    }

    override fun getPronunciationByLesson(lessonId: String): Flow<Result<List<Pronunciation>>> {
        if (lessonId.isBlank()) return flowOf(Result.success(emptyList()))
        val seedPronuns = CurriculumRegistry.getPronunciationByLesson(lessonId)

        return firestore.collection("pronunciation")
            .whereEqualTo("lessonId", lessonId)
            .asFlow { it.toPronunciation() }
            .map { result ->
                val list = result.getOrElse { emptyList() }
                val combined = (list + seedPronuns).distinctBy { it.id }.sortedBy { it.order }
                Result.success(combined)
            }
    }

    override fun getQuizzesByLesson(lessonId: String): Flow<Result<List<Quiz>>> {
        if (lessonId.isBlank()) return flowOf(Result.success(emptyList()))
        val seedQuizzes = CurriculumRegistry.getQuizzesByLesson(lessonId)

        return firestore.collection("quizzes")
            .whereEqualTo("lessonId", lessonId)
            .asFlow { it.toQuiz() }
            .map { result ->
                val list = result.getOrElse { emptyList() }.filter { it.type != "grammar_quick" }
                val combined = (list + seedQuizzes).distinctBy { it.id }.sortedBy { it.order }
                Result.success(combined)
            }
    }

    override fun getGrammarQuickQuizzesByLesson(lessonId: String): Flow<Result<List<Quiz>>> {
        if (lessonId.isBlank()) return flowOf(Result.success(emptyList()))
        val seedQuickQuizzes = CurriculumRegistry.getGrammarQuickQuizzesByLesson(lessonId)

        return firestore.collection("quizzes")
            .whereEqualTo("lessonId", lessonId)
            .asFlow { it.toQuiz() }
            .map { result ->
                val list = result.getOrElse { emptyList() }.filter { it.type == "grammar_quick" }
                val combined = (list + seedQuickQuizzes).distinctBy { it.id }.sortedBy { it.order }
                Result.success(combined)
            }
    }
}
