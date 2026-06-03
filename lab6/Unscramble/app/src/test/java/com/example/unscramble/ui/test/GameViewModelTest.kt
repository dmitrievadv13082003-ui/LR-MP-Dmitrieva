/*
 * Copyright (C) 2023 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.unscramble.ui.test

import com.example.unscramble.data.MAX_NO_OF_WORDS
import com.example.unscramble.data.SCORE_INCREASE
import com.example.unscramble.data.getUnscrambledWord
import com.example.unscramble.ui.GameViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GameViewModelTest {
    private val viewModel = GameViewModel()

    @Test
    fun gameViewModel_CorrectWordGuessed_ScoreUpdatedAndErrorFlagUnset() {
        val currentGameUiState = viewModel.uiState.value
        val correctPlayerWord = getUnscrambledWord(currentGameUiState.currentScrambledWord)

        viewModel.updateUserGuess(correctPlayerWord)
        viewModel.checkUserGuess()
        val updatedGameUiState = viewModel.uiState.value

        assertFalse(updatedGameUiState.isGuessedWordWrong)
        assertEquals(SCORE_AFTER_FIRST_CORRECT_ANSWER, updatedGameUiState.score)
    }

    @Test
    fun gameViewModel_IncorrectGuess_ErrorFlagSet() {
        val currentGameUiState = viewModel.uiState.value
        val currentScore = currentGameUiState.score
        val currentWordCount = currentGameUiState.currentWordCount
        val currentScrambledWord = currentGameUiState.currentScrambledWord

        viewModel.updateUserGuess("wrong answer")
        viewModel.checkUserGuess()
        val updatedGameUiState = viewModel.uiState.value

        assertTrue(updatedGameUiState.isGuessedWordWrong)
        assertEquals(currentScore, updatedGameUiState.score)
        assertEquals(currentWordCount, updatedGameUiState.currentWordCount)
        assertEquals(currentScrambledWord, updatedGameUiState.currentScrambledWord)
    }

    @Test
    fun gameViewModel_Initialization_FirstWordLoaded() {
        val gameUiState = viewModel.uiState.value

        assertFalse(gameUiState.currentScrambledWord.isBlank())
        assertEquals(1, gameUiState.currentWordCount)
        assertEquals(0, gameUiState.score)
        assertFalse(gameUiState.isGuessedWordWrong)
        assertFalse(gameUiState.isGameOver)
    }

    @Test
    fun gameViewModel_AllWordsGuessed_UiStateUpdatedCorrectly() {
        repeat(MAX_NO_OF_WORDS) {
            val currentGameUiState = viewModel.uiState.value
            val correctPlayerWord = getUnscrambledWord(currentGameUiState.currentScrambledWord)

            viewModel.updateUserGuess(correctPlayerWord)
            viewModel.checkUserGuess()
        }

        val finalGameUiState = viewModel.uiState.value
        assertTrue(finalGameUiState.isGameOver)
        assertEquals(MAX_NO_OF_WORDS, finalGameUiState.currentWordCount)
        assertEquals(SCORE_AFTER_ALL_CORRECT_ANSWERS, finalGameUiState.score)
        assertFalse(finalGameUiState.isGuessedWordWrong)
    }

    @Test
    fun gameViewModel_WordSkipped_ScoreUnchangedAndWordCountIncreased() {
        val currentGameUiState = viewModel.uiState.value

        viewModel.skipWord()
        val updatedGameUiState = viewModel.uiState.value

        assertFalse(updatedGameUiState.isGuessedWordWrong)
        assertEquals(currentGameUiState.score, updatedGameUiState.score)
        assertEquals(currentGameUiState.currentWordCount + 1, updatedGameUiState.currentWordCount)
        assertNotEquals(currentGameUiState.currentScrambledWord, updatedGameUiState.currentScrambledWord)
    }

    private companion object {
        const val SCORE_AFTER_FIRST_CORRECT_ANSWER = SCORE_INCREASE
        const val SCORE_AFTER_ALL_CORRECT_ANSWERS = SCORE_INCREASE * MAX_NO_OF_WORDS
    }
}
