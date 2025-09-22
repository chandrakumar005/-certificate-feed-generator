package com.solvians.showcase;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class CertificateUpdateGeneratorTest {
  @Nested
  class GenerateQuotes {

    @Test
    void happyPath_generateQuotes() {
      CertificateUpdateGenerator certificateUpdateGenerator =
          new CertificateUpdateGenerator(10, 100);
      // when
      List<String> quotes = certificateUpdateGenerator.generateQuotes();
      // then
      assertThat(quotes).isNotNull().hasSize(10 * 100);
    }
  }
}
