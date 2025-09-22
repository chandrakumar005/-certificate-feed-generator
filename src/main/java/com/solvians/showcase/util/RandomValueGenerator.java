package com.solvians.showcase.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.SecureRandom;
import java.util.Random;
import lombok.experimental.UtilityClass;

@UtilityClass
public class RandomValueGenerator {

  private static final Random RANDOM = new SecureRandom();

  private static final int SCALE_TWO_DECIMALS = 2;
  private static final int INCLUSIVE_BOUND = 1;

  public static double randomDoubleWithTwoDecimals(double min, double max) {
    double value = RANDOM.nextDouble(min, max);

    return BigDecimal.valueOf(value)
        .setScale(SCALE_TWO_DECIMALS, RoundingMode.HALF_UP)
        .doubleValue();
  }

  public static int randomIntInclusive(int min, int max) {
    return RANDOM.nextInt(min, max + INCLUSIVE_BOUND);
  }

  public static String randomChars(String chars, int len) {
    StringBuilder sb = new StringBuilder(len);

    for (int charPosition = 0; charPosition < len; charPosition++) {
      int randomIndex = RANDOM.nextInt(chars.length());

      sb.append(chars.charAt(randomIndex));
    }
    return sb.toString();
  }
}
