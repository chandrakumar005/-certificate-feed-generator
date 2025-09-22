package com.solvians.showcase;

import static com.solvians.showcase.model.Ask.generateRandomAsk;
import static com.solvians.showcase.model.Bid.generateRandomBid;

import com.solvians.showcase.model.Ask;
import com.solvians.showcase.model.Bid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CertificateUpdate {

  public static final String COMMA = ",";
  private final IsinGenerator isinGenerator;

  public CertificateUpdate() {
    this.isinGenerator = new IsinGenerator();
  }

  /**
   * Generates certificate update string with the current timestamp, random ISIN, and randomly
   * generated Bid and Ask prices and sizes
   */
  public String generateCertificateUpdate() {
    long timestamp = System.currentTimeMillis();
    String isin = isinGenerator.generateIsin();

    Bid randomBid = generateRandomBid();
    Ask randomAsk = generateRandomAsk();
    log.debug("Generated bid for price {} and size: {}", randomBid.price(), randomBid.size());
    log.debug("Generated ask for price {} and size: {}", randomAsk.price(), randomAsk.size());

    String certificateUpdate =
        String.join(
            COMMA,
            String.valueOf(timestamp),
            isin,
            String.valueOf(randomBid.price()),
            String.valueOf(randomBid.size()),
            String.valueOf(randomAsk.price()),
            String.valueOf(randomAsk.size()));
    log.info("Successfully certificate update for '{}'", certificateUpdate);
    return certificateUpdate;
  }
}
