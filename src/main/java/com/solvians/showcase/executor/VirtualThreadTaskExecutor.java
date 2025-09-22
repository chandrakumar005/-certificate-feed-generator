package com.solvians.showcase.executor;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.function.Supplier;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class VirtualThreadTaskExecutor implements AutoCloseable {

  private static final long SHUTDOWN_AWAIT_SECONDS = 5L;

  private final ExecutorService executorService;

  public VirtualThreadTaskExecutor(int threads) {
    // TODO:  Better to use virtual thread executor, but it is JDK 21 feature
    // ExecutorService vthreadExecutor = Executors.newVirtualThreadPerTaskExecutor();
    this.executorService = Executors.newFixedThreadPool(threads);
  }

  public <V> List<Future<V>> submitTasks(List<Supplier<V>> tasks) {
    List<Future<V>> futures = new ArrayList<>(tasks.size());
    for (Supplier<V> supplier : tasks) {
      futures.add(executorService.submit(supplier::get));
    }
    return futures;
  }

  public <V> List<V> collectResults(List<Future<V>> futures) {
    List<V> results = new ArrayList<>();

    for (Future<V> future : futures) {
      try {
        V value = future.get();
        results.add(value);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        cancelAll(futures);
        throw new RuntimeException("Interrupted while resolving tasks for: ", e);
      } catch (ExecutionException e) {
        cancelAll(futures);
        throw new RuntimeException("Task failed for: ", e);
      }
    }
    return results;
  }

  private <V> void cancelAll(List<Future<V>> futures) {
    futures.forEach(
        f -> {
          boolean cancelled = f.cancel(true);
          if (cancelled) {
            log.warn("Cancelled task");
          }
        });
  }

  @Override
  public void close() {
    log.info("Initiating executor shutdown");
    executorService.shutdown();

    try {
      if (!executorService.awaitTermination(SHUTDOWN_AWAIT_SECONDS, TimeUnit.SECONDS)) {
        log.warn(
            "Executor did not terminate within {}s, forcing shutdownNow", SHUTDOWN_AWAIT_SECONDS);
        executorService.shutdownNow();
      }
    } catch (InterruptedException e) {
      executorService.shutdownNow();
      Thread.currentThread().interrupt();
      log.warn("Interrupted while awaiting executor termination, forced shutdown");
    }

    log.debug("Executor shutdown complete");
  }
}
