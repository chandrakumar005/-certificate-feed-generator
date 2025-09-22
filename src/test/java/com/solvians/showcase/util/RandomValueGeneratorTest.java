package com.solvians.showcase.util;

import static com.solvians.showcase.util.RandomValueGenerator.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class RandomValueGeneratorTest {
  @Nested
  class RandomDoubleWithTwoDecimals {

    @Test
    void happyPath_returnsValue() {
      double min = 100.00;
      double max = 200.00;
      // when
      double value = randomDoubleWithTwoDecimals(min, max);
      // then
      assertThat(value).isGreaterThanOrEqualTo(min).isLessThanOrEqualTo(max);
    }

    @Test
    void invalidNumbers_throwsException() {
      assertThatThrownBy(() -> randomDoubleWithTwoDecimals(Double.NaN, 100.0))
          .isInstanceOf(IllegalArgumentException.class);

      assertThatThrownBy(() -> randomDoubleWithTwoDecimals(100.0, Double.POSITIVE_INFINITY))
          .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void minGreaterThanMax_throwsException() {
      assertThatThrownBy(() -> randomDoubleWithTwoDecimals(200.0, 100.0))
          .isInstanceOf(IllegalArgumentException.class);
    }
  }

  @Nested
  class RandomIntInclusive {
    @Test
    void happyPath_returnsValue() {
      int min = 1000;
      int max = 5000;
      // when
      int value = randomIntInclusive(min, max);
      // then
      assertThat(value).isBetween(min, max);
    }

    @Test
    void minGreaterThanMax_throwsException() {
      assertThatThrownBy(() -> randomIntInclusive(5000, 1000))
          .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void invalidNumberMax_throwsException() {
      assertThatThrownBy(() -> randomIntInclusive(100, Integer.MAX_VALUE))
          .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void invalidNumberMin_throwsException() {
      assertThatThrownBy(() -> randomIntInclusive(Integer.MAX_VALUE, 100))
          .isInstanceOf(IllegalArgumentException.class);
    }
  }
}
