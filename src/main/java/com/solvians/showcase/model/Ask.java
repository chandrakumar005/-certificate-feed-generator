package com.solvians.showcase.model;

import com.solvians.showcase.util.RandomValueGenerator;

public record Ask(double price, int size) {

  private static final double MIN_PRICE = 100.00;
  private static final double MAX_PRICE = 200.00;

  private static final int MIN_SIZE = 1_000;
  private static final int MAX_SIZE = 10_000;

  public static Ask generateRandomAsk() {
    double price = RandomValueGenerator.randomDoubleWithTwoDecimals(MIN_PRICE, MAX_PRICE);
    int size = RandomValueGenerator.randomIntInclusive(MIN_SIZE, MAX_SIZE);
    return new Ask(price, size);
  }
}
