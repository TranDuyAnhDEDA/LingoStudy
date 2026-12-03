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
import com.google.firebase.firestore.DocumentReference
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.tasks.await

data class SeedSummary(
    val levelsCount: Int,
    val unitsCount: Int,
    val lessonsCount: Int,
    val vocabularyCount: Int,
    val grammarCount: Int,
    val listeningCount: Int,
    val pronunciationCount: Int,
    val quizzesCount: Int
)

private data class BatchWriteOp(
    val docRef: DocumentReference,
    val data: Map<String, Any>
)

object FirestoreSeeder {

    private const val MAX_BATCH_OPS = 450

    suspend fun seedSampleData(
        firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    ): Result<SeedSummary> {
        return try {
            val ops = mutableListOf<BatchWriteOp>()

            ops += buildProgramOps(
                firestore = firestore,
                program = BeginnerCurriculumData.program,
                level = BeginnerCurriculumData.level,
                units = BeginnerCurriculumData.units,
                lessons = BeginnerCurriculumData.lessons,
                vocabularies = BeginnerCurriculumData.sampleVocabularies,
                grammars = BeginnerCurriculumData.sampleGrammars,
                listenings = BeginnerCurriculumData.sampleListenings,
                pronunciations = BeginnerCurriculumData.samplePronunciations,
                quizzes = BeginnerCurriculumData.sampleQuizzes + BeginnerCurriculumData.sampleGrammarQuickQuizzes
            )

            ops += buildProgramOps(
                firestore = firestore,
                program = KidsCurriculumData.program,
                level = KidsCurriculumData.level,
                units = KidsCurriculumData.units,
                lessons = KidsCurriculumData.lessons,
                vocabularies = KidsCurriculumData.vocabularies,
                grammars = KidsCurriculumData.grammars,
                listenings = KidsCurriculumData.listenings,
                pronunciations = KidsCurriculumData.pronunciations,
                quizzes = KidsCurriculumData.quizzes + KidsCurriculumData.grammarQuickQuizzes
            )

            ops += buildProgramOps(
                firestore = firestore,
                program = AdultsCurriculumData.program,
                level = AdultsCurriculumData.level,
                units = AdultsCurriculumData.units,
                lessons = AdultsCurriculumData.lessons,
                vocabularies = AdultsCurriculumData.vocabularies,
                grammars = AdultsCurriculumData.grammars,
                listenings = AdultsCurriculumData.listenings,
                pronunciations = AdultsCurriculumData.pronunciations,
                quizzes = AdultsCurriculumData.quizzes + AdultsCurriculumData.grammarQuickQuizzes
            )

            commitInBatches(firestore, ops)

            Result.success(
                SeedSummary(
                    levelsCount = CurriculumRegistry.levels.size,
                    unitsCount = CurriculumRegistry.units.size,
                    lessonsCount = CurriculumRegistry.lessons.size,
                    vocabularyCount = CurriculumRegistry.vocabularies.size,
                    grammarCount = CurriculumRegistry.grammars.size,
                    listeningCount = CurriculumRegistry.listenings.size,
                    pronunciationCount = CurriculumRegistry.pronunciations.size,
                    quizzesCount = CurriculumRegistry.quizzes.size + CurriculumRegistry.grammarQuickQuizzes.size
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun seedKidsCurriculumData(
        firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    ): Result<SeedSummary> {
        return seedSingleProgram(
            firestore = firestore,
            program = KidsCurriculumData.program,
            level = KidsCurriculumData.level,
            units = KidsCurriculumData.units,
            lessons = KidsCurriculumData.lessons,
            vocabularies = KidsCurriculumData.vocabularies,
            grammars = KidsCurriculumData.grammars,
            listenings = KidsCurriculumData.listenings,
            pronunciations = KidsCurriculumData.pronunciations,
            quizzes = KidsCurriculumData.quizzes + KidsCurriculumData.grammarQuickQuizzes
        )
    }

    suspend fun seedAdultsCurriculumData(
        firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
    ): Result<SeedSummary> {
        return seedSingleProgram(
            firestore = firestore,
            program = AdultsCurriculumData.program,
            level = AdultsCurriculumData.level,
            units = AdultsCurriculumData.units,
            lessons = AdultsCurriculumData.lessons,
            vocabularies = AdultsCurriculumData.vocabularies,
            grammars = AdultsCurriculumData.grammars,
            listenings = AdultsCurriculumData.listenings,
            pronunciations = AdultsCurriculumData.pronunciations,
            quizzes = AdultsCurriculumData.quizzes + AdultsCurriculumData.grammarQuickQuizzes
        )
    }

    private suspend fun seedSingleProgram(
        firestore: FirebaseFirestore,
        program: LearningProgram,
        level: Level,
        units: List<Unit>,
        lessons: List<Lesson>,
        vocabularies: List<Vocabulary>,
        grammars: List<Grammar>,
        listenings: List<Listening>,
        pronunciations: List<Pronunciation>,
        quizzes: List<Quiz>
    ): Result<SeedSummary> {
        return try {
            val ops = buildProgramOps(
                firestore = firestore,
                program = program,
                level = level,
                units = units,
                lessons = lessons,
                vocabularies = vocabularies,
                grammars = grammars,
                listenings = listenings,
                pronunciations = pronunciations,
                quizzes = quizzes
            )
            commitInBatches(firestore, ops)

            Result.success(
                SeedSummary(
                    levelsCount = 1,
                    unitsCount = units.size,
                    lessonsCount = lessons.size,
                    vocabularyCount = vocabularies.size,
                    grammarCount = grammars.size,
                    listeningCount = listenings.size,
                    pronunciationCount = pronunciations.size,
                    quizzesCount = quizzes.size
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private fun buildProgramOps(
        firestore: FirebaseFirestore,
        program: LearningProgram,
        level: Level,
        units: List<Unit>,
        lessons: List<Lesson>,
        vocabularies: List<Vocabulary>,
        grammars: List<Grammar>,
        listenings: List<Listening>,
        pronunciations: List<Pronunciation>,
        quizzes: List<Quiz>
    ): List<BatchWriteOp> {
        val ops = mutableListOf<BatchWriteOp>()

        ops += BatchWriteOp(
            firestore.collection("programs").document(program.id),
            mapOf(
                "title" to program.title,
                "titleVi" to (program.titleVi ?: ""),
                "description" to program.description,
                "descriptionVi" to (program.descriptionVi ?: ""),
                "targetAudience" to program.targetAudience,
                "targetAudienceVi" to (program.targetAudienceVi ?: ""),
                "learningObjectives" to program.learningObjectives,
                "learningObjectivesVi" to (program.learningObjectivesVi ?: emptyList()),
                "order" to program.order,
                "isPublished" to program.isPublished,
                "iconEmoji" to program.iconEmoji,
                "levelIds" to program.levelIds,
                "isAvailable" to program.isAvailable
            )
        )

        ops += BatchWriteOp(
            firestore.collection("levels").document(level.id),
            mapOf(
                "programId" to level.programId,
                "name" to level.name,
                "nameVi" to (level.nameVi ?: ""),
                "description" to level.description,
                "descriptionVi" to (level.descriptionVi ?: ""),
                "order" to level.order,
                "xpRequired" to level.xpRequired
            )
        )

        units.forEach { u ->
            ops += BatchWriteOp(
                firestore.collection("units").document(u.id),
                mapOf(
                    "levelId" to u.levelId,
                    "programId" to u.programId,
                    "title" to u.title,
                    "titleVi" to (u.titleVi ?: ""),
                    "description" to u.description,
                    "descriptionVi" to (u.descriptionVi ?: ""),
                    "order" to u.order,
                    "learningObjectives" to u.learningObjectives,
                    "learningObjectivesVi" to (u.learningObjectivesVi ?: emptyList()),
                    "estimatedMinutes" to u.estimatedMinutes,
                    "isPublished" to u.isPublished
                )
            )
        }

        lessons.forEach { l ->
            ops += BatchWriteOp(
                firestore.collection("lessons").document(l.id),
                mapOf(
                    "unitId" to l.unitId,
                    "programId" to l.programId,
                    "title" to l.title,
                    "titleVi" to (l.titleVi ?: ""),
                    "description" to l.description,
                    "descriptionVi" to (l.descriptionVi ?: ""),
                    "order" to l.order,
                    "estimatedMinutes" to l.estimatedMinutes,
                    "xpReward" to l.xpReward,
                    "isPublished" to l.isPublished
                )
            )
        }

        vocabularies.forEach { v ->
            ops += BatchWriteOp(
                firestore.collection("vocabulary").document(v.id),
                mapOf(
                    "lessonId" to v.lessonId,
                    "word" to v.word,
                    "meaning" to v.meaning,
                    "meaningVi" to (v.meaningVi ?: ""),
                    "partOfSpeech" to v.partOfSpeech,
                    "example" to v.example,
                    "exampleVi" to (v.exampleVi ?: ""),
                    "translation" to v.translation,
                    "audioUrl" to (v.audioUrl ?: ""),
                    "imageUrl" to (v.imageUrl ?: ""),
                    "order" to v.order
                )
            )
        }

        grammars.forEach { g ->
            ops += BatchWriteOp(
                firestore.collection("grammar").document(g.id),
                mapOf(
                    "lessonId" to g.lessonId,
                    "title" to g.title,
                    "titleVi" to (g.titleVi ?: ""),
                    "explanation" to g.explanation,
                    "explanationVi" to (g.explanationVi ?: ""),
                    "examples" to g.examples,
                    "examplesVi" to (g.examplesVi ?: emptyList()),
                    "order" to g.order
                )
            )
        }

        listenings.forEach { lis ->
            ops += BatchWriteOp(
                firestore.collection("listening").document(lis.id),
                mapOf(
                    "lessonId" to lis.lessonId,
                    "title" to lis.title,
                    "titleVi" to (lis.titleVi ?: ""),
                    "audioUrl" to (lis.audioUrl ?: ""),
                    "transcript" to lis.transcript,
                    "transcriptVi" to (lis.transcriptVi ?: ""),
                    "difficulty" to lis.difficulty,
                    "order" to lis.order
                )
            )
        }

        pronunciations.forEach { p ->
            ops += BatchWriteOp(
                firestore.collection("pronunciation").document(p.id),
                mapOf(
                    "lessonId" to p.lessonId,
                    "word" to p.word,
                    "phonetic" to p.phonetic,
                    "audioUrl" to (p.audioUrl ?: ""),
                    "targetScore" to p.targetScore,
                    "instructionVi" to (p.instructionVi ?: ""),
                    "order" to p.order
                )
            )
        }

        quizzes.forEach { q ->
            ops += BatchWriteOp(
                firestore.collection("quizzes").document(q.id),
                mapOf(
                    "lessonId" to q.lessonId,
                    "type" to q.type,
                    "question" to q.question,
                    "questionVi" to (q.questionVi ?: ""),
                    "options" to q.options,
                    "correctAnswer" to q.correctAnswer,
                    "explanationVi" to (q.explanationVi ?: ""),
                    "xpReward" to q.xpReward,
                    "order" to q.order
                )
            )
        }

        return ops
    }

    private suspend fun commitInBatches(
        firestore: FirebaseFirestore,
        ops: List<BatchWriteOp>
    ) {
        ops.chunked(MAX_BATCH_OPS).forEach { chunk ->
            val batch = firestore.batch()
            chunk.forEach { op ->
                batch.set(op.docRef, op.data, SetOptions.merge())
            }
            batch.commit().await()
        }
    }
}
