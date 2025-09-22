package com.solvians.showcase;

import static com.solvians.showcase.CertificateUpdate.COMMA;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class CertificateUpdateTest {
  private final CertificateUpdate generator = new CertificateUpdate();

  @Nested
  class GenerateCertificateUpdate {
    @Test
    void happyPath_generatesCertificateUpdate() {
      // when
      String line = generator.generateCertificateUpdate();
      // then
      String[] parts = line.split(COMMA);

      assertThat(parts).hasSize(6);
      assertThat(parts[0]).matches("\\d+");
      assertThat(parts[1]).hasSize(12);
      assertBid(parts);
      assertAsk(parts);
    }

    private void assertAsk(String[] parts) {
      assertThat(Double.parseDouble(parts[4])).isBetween(100.00, 200.00);
      assertThat(Integer.parseInt(parts[5])).isBetween(1000, 10000);
    }

    private void assertBid(String[] parts) {
      assertThat(Double.parseDouble(parts[2])).isBetween(100.00, 200.00);
      assertThat(Integer.parseInt(parts[3])).isBetween(1000, 5000);
    }
  }
}
