package com.solvians.showcase;

import static org.assertj.core.api.Assertions.assertThat;

import com.solvians.showcase.util.IsinCheckDigitHelper;
import java.util.stream.Stream;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class IsinCheckDigitHelperTest {

  private final IsinCheckDigitHelper isinGenerator = new IsinCheckDigitHelper();

  @Nested
  class toNumericString {
    @ParameterizedTest
    @MethodSource("provideIsinAndExpectedDigits")
    void happyPath_convertIsinToDigitsCorrectly(String isinBase, String expectedDigits) {
      // when
      String actual = isinGenerator.toNumericString(isinBase);
      // then
      assertThat(actual).isEqualTo(expectedDigits);
    }

    private static Stream<Arguments> provideIsinAndExpectedDigits() {
      return Stream.of(
          Arguments.of("DE123456789", "13 14 1 2 3 4 5 6 7 8 9"),
          Arguments.of("US037833100", "30 28 0 3 7 8 3 3 1 0 0"),
          Arguments.of("JU8DM2VD0OO0", "19 30 8 13 22 2 31 13 0 24 24 0"),
          Arguments.of("GB000263494", "16 11 0 0 0 2 6 3 4 9 4"));
    }
  }
}
