package com.example.mystudyapp.data.seed

import com.example.mystudyapp.data.model.Quiz
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CurriculumDataIntegrityTest {

    @Test
    fun `all programs levels units and lessons are complete and available`() {
        assertEquals(3, CurriculumRegistry.programs.size)
        assertTrue(CurriculumRegistry.programs.all { it.isAvailable && it.isPublished })
        assertEquals(3, CurriculumRegistry.levels.size)
        assertEquals(30, CurriculumRegistry.units.size)
        assertEquals(90, CurriculumRegistry.lessons.size)
    }

    @Test
    fun `all entity ids are globally unique`() {
        assertUniqueIds(CurriculumRegistry.programs.map { it.id }, "program")
        assertUniqueIds(CurriculumRegistry.levels.map { it.id }, "level")
        assertUniqueIds(CurriculumRegistry.units.map { it.id }, "unit")
        assertUniqueIds(CurriculumRegistry.lessons.map { it.id }, "lesson")
        assertUniqueIds(CurriculumRegistry.vocabularies.map { it.id }, "vocabulary")
        assertUniqueIds(CurriculumRegistry.grammars.map { it.id }, "grammar")
        assertUniqueIds(CurriculumRegistry.grammarQuickQuizzes.map { it.id }, "grammarQuickQuiz")
        assertUniqueIds(CurriculumRegistry.listenings.map { it.id }, "listening")
        assertUniqueIds(CurriculumRegistry.pronunciations.map { it.id }, "pronunciation")
        assertUniqueIds(CurriculumRegistry.quizzes.map { it.id }, "quiz")

        val allQuizIds = (CurriculumRegistry.quizzes + CurriculumRegistry.grammarQuickQuizzes).map { it.id }
        assertUniqueIds(allQuizIds, "allQuizzesCombined")
    }

    @Test
    fun `all parent references are valid with no orphans`() {
        val programIds = CurriculumRegistry.programs.map { it.id }.toSet()
        val levelIds = CurriculumRegistry.levels.map { it.id }.toSet()
        val unitIds = CurriculumRegistry.units.map { it.id }.toSet()
        val lessonIds = CurriculumRegistry.lessons.map { it.id }.toSet()

        CurriculumRegistry.levels.forEach { level ->
            assertTrue("Orphan level ${level.id}", level.programId in programIds)
        }
        CurriculumRegistry.units.forEach { unit ->
            assertTrue("Orphan unit ${unit.id} program", unit.programId in programIds)
            assertTrue("Orphan unit ${unit.id} level", unit.levelId in levelIds)
        }
        CurriculumRegistry.lessons.forEach { lesson ->
            assertTrue("Orphan lesson ${lesson.id} program", lesson.programId in programIds)
            assertTrue("Orphan lesson ${lesson.id} unit", lesson.unitId in unitIds)
        }
        CurriculumRegistry.vocabularies.forEach { v ->
            assertTrue("Orphan vocab ${v.id}", v.lessonId in lessonIds)
        }
        CurriculumRegistry.grammars.forEach { g ->
            assertTrue("Orphan grammar ${g.id}", g.lessonId in lessonIds)
        }
        CurriculumRegistry.grammarQuickQuizzes.forEach { q ->
            assertTrue("Orphan quickQuiz ${q.id}", q.lessonId in lessonIds)
        }
        CurriculumRegistry.listenings.forEach { l ->
            assertTrue("Orphan listening ${l.id}", l.lessonId in lessonIds)
        }
        CurriculumRegistry.pronunciations.forEach { p ->
            assertTrue("Orphan pronunciation ${p.id}", p.lessonId in lessonIds)
        }
        CurriculumRegistry.quizzes.forEach { q ->
            assertTrue("Orphan quiz ${q.id}", q.lessonId in lessonIds)
        }
    }

    @Test
    fun `every lesson has exact expected item counts and valid content`() {
        CurriculumRegistry.lessons.forEach { lesson ->
            val vocabs = CurriculumRegistry.getVocabularyByLesson(lesson.id)
            val grammars = CurriculumRegistry.getGrammarByLesson(lesson.id)
            val quickQuizzes = CurriculumRegistry.getGrammarQuickQuizzesByLesson(lesson.id)
            val listenings = CurriculumRegistry.getListeningByLesson(lesson.id)
            val pronunciations = CurriculumRegistry.getPronunciationByLesson(lesson.id)
            val quizzes = CurriculumRegistry.getQuizzesByLesson(lesson.id)

            assertEquals("Vocab count mismatch for ${lesson.id}", 10, vocabs.size)
            assertEquals("Grammar count mismatch for ${lesson.id}", 1, grammars.size)
            assertEquals("QuickQuiz count mismatch for ${lesson.id}", 5, quickQuizzes.size)
            assertEquals("Listening count mismatch for ${lesson.id}", 10, listenings.size)
            assertEquals("Pronunciation count mismatch for ${lesson.id}", 3, pronunciations.size)
            assertEquals("Quiz count mismatch for ${lesson.id}", 15, quizzes.size)

            vocabs.forEach { v ->
                assertTrue("Blank word in ${v.id}", v.word.isNotBlank())
                assertTrue("Blank meaningVi in ${v.id}", !v.meaningVi.isNullOrBlank())
                assertTrue("Blank example in ${v.id}", v.example.isNotBlank())
            }

            grammars.forEach { g ->
                assertTrue("Blank grammar title in ${g.id}", g.title.isNotBlank())
                assertTrue("Blank grammar explanationVi in ${g.id}", !g.explanationVi.isNullOrBlank())
                assertTrue("Empty grammar examples in ${g.id}", g.examples.isNotEmpty())
            }

            listenings.forEach { l ->
                assertTrue("Blank listening title in ${l.id}", l.title.isNotBlank())
                assertTrue("Blank listening transcript in ${l.id}", l.transcript.isNotBlank())
            }

            pronunciations.forEach { p ->
                assertTrue("Blank pronunciation word in ${p.id}", p.word.isNotBlank())
                assertTrue("Blank pronunciation phonetic in ${p.id}", p.phonetic.isNotBlank())
            }

            quickQuizzes.forEach { q ->
                assertValidQuiz(q, expectedType = "grammar_quick")
            }

            quizzes.forEach { q ->
                assertValidQuiz(q, expectedType = "multiple_choice")
            }
        }
    }

    private fun assertValidQuiz(quiz: Quiz, expectedType: String) {
        assertEquals("Quiz type mismatch for ${quiz.id}", expectedType, quiz.type)
        assertTrue("Blank question in ${quiz.id}", quiz.question.isNotBlank())
        assertTrue("Blank explanationVi in ${quiz.id}", !quiz.explanationVi.isNullOrBlank())
        assertEquals("Options count mismatch for ${quiz.id}", 4, quiz.options.size)
        assertTrue("Blank option in ${quiz.id}", quiz.options.all { it.isNotBlank() })
        assertEquals("Duplicate options in ${quiz.id}", 4, quiz.options.distinct().size)
        assertTrue(
            "correctAnswer '${quiz.correctAnswer}' not in options ${quiz.options} for ${quiz.id}",
            quiz.correctAnswer in quiz.options
        )
    }

    private fun assertUniqueIds(ids: List<String>, label: String) {
        val duplicates = ids.groupingBy { it }.eachCount().filter { it.value > 1 }.keys
        assertTrue("Duplicate $label IDs found: $duplicates", duplicates.isEmpty())
    }
}
