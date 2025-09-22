package com.solvians.showcase;

import static com.solvians.showcase.util.IsinCheckDigitHelper.EMPTY_SPACE;
import static com.solvians.showcase.util.RandomValueGenerator.randomChars;

import com.solvians.showcase.util.IsinCheckDigitHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class IsinGenerator {
  private final IsinCheckDigitHelper isinCheckDigitHelper;

  public IsinGenerator() {
    this.isinCheckDigitHelper = new IsinCheckDigitHelper();
  }

  private static final int COUNTRY_CODE_LENGTH = 2;
  private static final int BASE_LENGTH = 9;
  private static final int TWO = 2;
  private static final int TEN = 10;
  private static final int NINE = 9;

  private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
  private static final String ALPHANUMERIC = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

  /**
   * Generates 12-character ISIN (International Securities Identification Number)
   *
   * <p>Format: 2 letters (country code) + 9 alphanumeric characters + 1 check digit
   *
   * <p>Example: DE123456789
   *
   * @return generated ISIN string
   */
  public String generateIsin() {
    String isinBase =
        randomChars(ALPHABET, COUNTRY_CODE_LENGTH) + randomChars(ALPHANUMERIC, BASE_LENGTH);
    log.info("Generated isin base, without check digit '{}'", isinBase);

    int checkDigit = calculateCheckDigit(isinBase);
    String fullIsin = isinBase + checkDigit;

    log.info("Successfully generated isin '{}'", fullIsin);
    return fullIsin;
  }

  /* default */ int calculateCheckDigit(String isinBase) {
    String numericString = isinCheckDigitHelper.toNumericString(isinBase);

    String[] digits = numericString.split(EMPTY_SPACE);
    List<Integer> processedDigits = new ArrayList<>();

    int sum = 0;
    boolean shouldDouble = true;
    for (int index = digits.length - 1; index >= 0; index--) {
      int digit = Integer.parseInt(digits[index]);

      if (shouldDouble) {
        digit *= TWO;
      }
      processedDigits.add(digit);

      if (digit > NINE) {
        int tens = digit / TEN;
        int ones = digit % TEN;
        digit = tens + ones;
      }

      sum += digit;
      shouldDouble = !shouldDouble;
    }
    Collections.reverse(processedDigits);
    log.debug("Processed digits - every second digit doubled {}", processedDigits);
    log.debug("Sum of processed digits {}", sum);

    // Find the smallest multiple of TEN greater than or equal to sum
    int quotient = (sum + NINE) / TEN;
    int nextMultipleOf10 = quotient * TEN;

    int checkDigit = nextMultipleOf10 - sum;
    log.debug(
        "Next multiple of 10: {}, Sum: {}, final check digit: {}",
        nextMultipleOf10,
        sum,
        checkDigit);
    return checkDigit;
  }
}
