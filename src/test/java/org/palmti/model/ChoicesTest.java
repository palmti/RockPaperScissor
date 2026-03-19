package org.palmti.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;
class ChoicesTest {

    @ParameterizedTest
    @CsvSource({
            "1, ROCK",
            "2, PAPER",
            "3, SCISSOR"
    })    void getByNum_ShouldReturnCorrectChoices(int num, Choices expected) {
        assertEquals(expected, Choices.getByNum(num));
    }

    @Test
    void getByNum_shouldThrow_ForBadInput() {
        var exception = assertThrows(IllegalArgumentException.class, () -> Choices.getByNum(99));
        assertEquals("No choice for int 99", exception.getMessage());
    }

    @ParameterizedTest
    @CsvSource({
            "ROCK, SCISSOR, true",
            "ROCK, PAPER, false",
            "ROCK, ROCK, false",
            "SCISSOR, PAPER, true",
            "SCISSOR, ROCK, false",
            "SCISSOR, SCISSOR, false",
            "PAPER, ROCK, true",
            "PAPER, SCISSOR, false",
            "PAPER, PAPER, false"
    })
    void beats_ShouldResolveCorrectly(Choices choice, Choices opponent, boolean expected) {
        assertEquals(expected, choice.beats(opponent));
    }
}