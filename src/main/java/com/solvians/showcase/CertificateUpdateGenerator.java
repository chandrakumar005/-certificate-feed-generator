package com.solvians.showcase;

import com.solvians.showcase.executor.VirtualThreadTaskExecutor;
import java.util.*;
import java.util.concurrent.Future;
import java.util.function.Supplier;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CertificateUpdateGenerator {
  private final int threads;
  private final int quotes;
  private final VirtualThreadTaskExecutor taskExecutor;

  public CertificateUpdateGenerator(int threads, int quotes) {
    this.quotes = quotes;
    this.threads = threads;
    this.taskExecutor = new VirtualThreadTaskExecutor(threads);

    Runtime.getRuntime().addShutdownHook(new Thread(taskExecutor::close));
  }

  public List<String> generateQuotes() {
    List<Supplier<String>> certificateUpdateSuppliers = new ArrayList<>();
    for (int i = 0; i < threads * quotes; i++) {
      CertificateUpdate service = new CertificateUpdate();
      certificateUpdateSuppliers.add(service::generateCertificateUpdate);
    }

    if (certificateUpdateSuppliers.isEmpty()) {
      log.info("No certificate updates to process");
      return Collections.emptyList();
    }
    log.info(
        "Submitting {} certificate update tasks for processing", certificateUpdateSuppliers.size());

    List<Future<String>> futures = taskExecutor.submitTasks(certificateUpdateSuppliers);
    List<String> results = taskExecutor.collectResults(futures);

    log.info("Successfully generated {} certificate updates", results.size());
    return results;
  }
}
