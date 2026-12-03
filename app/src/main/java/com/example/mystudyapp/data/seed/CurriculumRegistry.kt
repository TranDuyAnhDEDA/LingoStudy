package com.example.mystudyapp.data.seed

import com.example.mystudyapp.data.model.Grammar
import com.example.mystudyapp.data.model.LearningProgram
import com.example.mystudyapp.data.model.Lesson
import com.example.mystudyapp.data.model.Level
import com.example.mystudyapp.data.model.Listening
import com.example.mystudyapp.data.model.Pronunciation
import com.example.mystudyapp.data.model.Quiz
import com.example.mystudyapp.data.model.Unit
import com.example.mystudyapp.data.model.Vocabulary

object CurriculumRegistry {

    val programs: List<LearningProgram> = listOf(
        BeginnerCurriculumData.program,
        KidsCurriculumData.program,
        AdultsCurriculumData.program
    )

    val levels: List<Level> = listOf(
        BeginnerCurriculumData.level,
        KidsCurriculumData.level,
        AdultsCurriculumData.level
    )

    val units: List<Unit> by lazy {
        BeginnerCurriculumData.units + KidsCurriculumData.units + AdultsCurriculumData.units
    }

    val lessons: List<Lesson> by lazy {
        BeginnerCurriculumData.lessons + KidsCurriculumData.lessons + AdultsCurriculumData.lessons
    }

    val vocabularies: List<Vocabulary> by lazy {
        BeginnerCurriculumData.sampleVocabularies + KidsCurriculumData.vocabularies + AdultsCurriculumData.vocabularies
    }

    val grammars: List<Grammar> by lazy {
        BeginnerCurriculumData.sampleGrammars + KidsCurriculumData.grammars + AdultsCurriculumData.grammars
    }

    val grammarQuickQuizzes: List<Quiz> by lazy {
        BeginnerCurriculumData.sampleGrammarQuickQuizzes + KidsCurriculumData.grammarQuickQuizzes + AdultsCurriculumData.grammarQuickQuizzes
    }

    val listenings: List<Listening> by lazy {
        BeginnerCurriculumData.sampleListenings + KidsCurriculumData.listenings + AdultsCurriculumData.listenings
    }

    val pronunciations: List<Pronunciation> by lazy {
        BeginnerCurriculumData.samplePronunciations + KidsCurriculumData.pronunciations + AdultsCurriculumData.pronunciations
    }

    val quizzes: List<Quiz> by lazy {
        BeginnerCurriculumData.sampleQuizzes + KidsCurriculumData.quizzes + AdultsCurriculumData.quizzes
    }

    fun getProgram(programId: String): LearningProgram? =
        programs.firstOrNull { it.id == programId }

    fun getLevelsByProgram(programId: String): List<Level> =
        levels.filter { it.programId == programId }.sortedBy { it.order }

    fun getLevel(levelId: String): Level? =
        levels.firstOrNull { it.id == levelId }

    fun getUnitsByLevel(levelId: String): List<Unit> =
        units.filter { it.levelId == levelId }.sortedBy { it.order }

    fun getUnit(unitId: String): Unit? =
        units.firstOrNull { it.id == unitId }

    fun getLessonsByUnit(unitId: String): List<Lesson> =
        lessons.filter { it.unitId == unitId }.sortedBy { it.order }

    fun getLesson(lessonId: String): Lesson? =
        lessons.firstOrNull { it.id == lessonId }

    fun getVocabularyByLesson(lessonId: String): List<Vocabulary> =
        vocabularies.filter { it.lessonId == lessonId }.sortedBy { it.order }

    fun getGrammarByLesson(lessonId: String): List<Grammar> =
        grammars.filter { it.lessonId == lessonId }.sortedBy { it.order }

    fun getGrammarQuickQuizzesByLesson(lessonId: String): List<Quiz> =
        grammarQuickQuizzes.filter { it.lessonId == lessonId }.sortedBy { it.order }

    fun getListeningByLesson(lessonId: String): List<Listening> =
        listenings.filter { it.lessonId == lessonId }.sortedBy { it.order }

    fun getPronunciationByLesson(lessonId: String): List<Pronunciation> =
        pronunciations.filter { it.lessonId == lessonId }.sortedBy { it.order }

    fun getQuizzesByLesson(lessonId: String): List<Quiz> =
        quizzes.filter { it.lessonId == lessonId }.sortedBy { it.order }
}
