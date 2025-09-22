package com.solvians.showcase;

import java.util.List;
import lombok.extern.slf4j.Slf4j;

/** Hello world! */
@Slf4j
public class App {
  public App(String threads, String quotes) {}

  public static void main(String[] args) {
    if (args.length >= 2) {
      int threads = Integer.parseInt(args[0]);
      int quotes = Integer.parseInt(args[1]);

      CertificateUpdateGenerator certificateUpdateGenerator =
          new CertificateUpdateGenerator(threads, quotes);
      List<String> generatedQuotes = certificateUpdateGenerator.generateQuotes();
      log.info("Successfully generated {} quotes using {} threads", generatedQuotes, threads);
      System.exit(0);
    }
    throw new RuntimeException(
        "Expect at least number of threads and number of quotes. But got: " + args);
  }
}
