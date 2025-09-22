package com.solvians.showcase;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class IsinGeneratorTest {

  private static final IsinGenerator isinGenerator = new IsinGenerator();

  @Nested
  class GenerateISIN {
    @Test
    void shouldGenerateValidISINOfCorrectLength() {
      // when
      String isin = isinGenerator.generateIsin();
      // then
      assertThat(isin).hasSize(12);
      assertThat(isin.substring(0, 2)).matches("[A-Z]{2}");
      assertThat(isin.substring(2, 11)).matches("[A-Z0-9]{9}");
      assertThat(isin.charAt(11)).isBetween('0', '9');
    }
  }

  @Nested
  class CalculateCheckDigit {
    @ParameterizedTest
    @MethodSource("provideIsinAndExpectedDigits")
    void happyPath_returnsCorrectDigits(String isin, int expectedDigits) {
      // when
      int actual = isinGenerator.calculateCheckDigit(isin);
      // then
      assertThat(actual).isEqualTo(expectedDigits);
    }

    private static Stream<Arguments> provideIsinAndExpectedDigits() {
      return Stream.of(Arguments.of("DE123456789", 4), Arguments.of("US037833100", 7));
    }
  }
}
