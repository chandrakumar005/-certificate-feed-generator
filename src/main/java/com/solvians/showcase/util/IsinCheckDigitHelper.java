package com.solvians.showcase.util;

import java.util.*;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class IsinCheckDigitHelper {

  private static final Map<Character, Integer> CHAR_TO_DIGIT = createCharToDigitMap();

  private static final int LETTER_BASE_VALUE = 10;
  private static final int LETTER_COUNT = 26;

  public static final String EMPTY_SPACE = " ";

  public String toNumericString(String isinBase) {
    String numericString =
        isinBase
            .toUpperCase()
            .chars()
            .mapToObj(c -> convertCharToDigitString((char) c))
            .filter(s -> !s.isEmpty())
            .collect(Collectors.joining(EMPTY_SPACE));

    log.debug("Input '{}' converted into numeric string '{}'", isinBase, numericString);
    return numericString;
  }

  private String convertCharToDigitString(char c) {
    if (Character.isDigit(c)) {
      return String.valueOf(c);
    }

    Integer digit = CHAR_TO_DIGIT.get(Character.toUpperCase(c));
    return digit.toString();
  }

  private static Map<Character, Integer> createCharToDigitMap() {
    Map<Character, Integer> letterNumericValues = HashMap.newHashMap(LETTER_COUNT);

    for (char letter = 'A'; letter <= 'Z'; letter++) {
      int offset = letter - 'A';
      letterNumericValues.put(letter, LETTER_BASE_VALUE + offset);
    }
    return letterNumericValues;
  }
}
