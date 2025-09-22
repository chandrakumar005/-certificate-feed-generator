package com.solvians.showcase.model;

import com.solvians.showcase.util.RandomValueGenerator;

public record Bid(double price, int size) {

  private static final double MIN_PRICE = 100.00;
  private static final double MAX_PRICE = 200.00;

  private static final int MIN_SIZE = 1_000;
  private static final int MAX_SIZE = 5_000;

  public static Bid generateRandomBid() {
    double price = RandomValueGenerator.randomDoubleWithTwoDecimals(MIN_PRICE, MAX_PRICE);
    int size = RandomValueGenerator.randomIntInclusive(MIN_SIZE, MAX_SIZE);
    return new Bid(price, size);
  }
}
