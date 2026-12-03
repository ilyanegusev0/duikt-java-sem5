import enums.State;
import models.TextRecognizer;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TextRecognizerTest {
    TextRecognizer recognizer = new TextRecognizer();

    @ParameterizedTest
    @CsvSource({
            "A, S",
            "T, ONE",
            "TE, TWO",
            "TES, THREE",
            "TEST, F",

            "abcdef, S",
            "abcTdef, S",
            "abcTEdef, S",
            "abcTESdef, S",
            "abcTESTdef, F",

            "TT, ONE",
            "TTE, TWO",
            "TTES, THREE",
            "TTEST, F",
            "TET, ONE",
            "TETE, TWO",
            "TETES, THREE",
            "TETEST, F",
            "TEST, F",
            "TESTE, F",
            "TESTES, F",
            "TESTT, F",
            "TESTTE, F",
            "TESTTES, F",
            "TESTTEST, F",

            "TES V: Skyrim, S"
    })
    void shouldRecognizeExpectedState(String input, State expectedState) {
        assertEquals(expectedState, recognizer.process(input));
    }

    @ParameterizedTest
    @NullSource
    void shouldReturnStateSWhenInputIsNull(String input) {
        assertEquals(State.S, recognizer.process(input));
    }
}