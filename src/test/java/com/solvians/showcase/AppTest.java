package com.solvians.showcase;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class AppTest {

  @Test
  void expectTwoIntArgs() {
    assertThatThrownBy(() -> App.main(new String[] {"xxx"}))
        .isInstanceOf(RuntimeException.class)
        .hasMessageContaining("Expect at least number of threads and number of quotes");

    assertThatThrownBy(() -> App.main(new String[] {"xxx", "zzz"}))
        .isInstanceOf(NumberFormatException.class)
        .hasMessage("For input string: \"xxx\"");

    assertThatThrownBy(() -> App.main(new String[] {"10", "zzz"}))
        .isInstanceOf(NumberFormatException.class)
        .hasMessage("For input string: \"zzz\"");
  }
}
