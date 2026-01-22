package se.jolod;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class FizzbuzzTest {
    @DisplayName("When the input is divisible by 3")
    @Nested
    class DivisibleBy3 {
        @DisplayName("and NOT divisible by 5, then it should return 'Fizz'")
        @ParameterizedTest
        @ValueSource(ints = {-3, 3, 21})
        void fizz(int input) {
            assertEquals("Fizz", Fizzbuzz.fizzbuzz(input));
        }

        @DisplayName("and divisible by 5, then it should return 'Fizzbuzz'")
        @ParameterizedTest
        @ValueSource(ints = {-105, 0, 15, 30})
        void fizzbuzz(int input) {
            assertEquals("Fizzbuzz", Fizzbuzz.fizzbuzz(input));
        }
    }

    @DisplayName("When the input is NOT divisible by 3")
    @Nested
    class NotDivisibleBy3 {
        @DisplayName("but IS divisible by 5, then it should return 'Buzz'")
        @ParameterizedTest
        @ValueSource(ints = {5, 10, 35})
        void buzz(int input) {
            assertEquals("Buzz", Fizzbuzz.fizzbuzz(input));
        }

        @DisplayName("and NOT divisible by 5, then it should return the number stringified")
        @ParameterizedTest
        @CsvSource({"-11, -11", "1, 1", "2, 2", "7, 7"})
        void stringified(int input, String expected) {
            assertEquals(expected, Fizzbuzz.fizzbuzz(input));
        }
    }
}
