package ge.bo.virtual.threads.virtualthreads;

import ge.bo.virtual.threads.virtualthreads.util.Util;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.stream.IntStream;

@Slf4j
@SpringBootTest
@Import(TestcontainersConfiguration.class)
class VirtualThreadsApplicationTests {

    private static final int NUMBER_OF_TASKS = 1000_000;

    @Test
    void simpleVirtualThreadTest() {
        Thread.Builder.OfVirtual builder = Thread.ofVirtual();
        builder.start(() -> log.info("Hello from simple virtual thread!"));
    }

    @Test
    void factoryVirtualThreadTest() {
        Thread.Builder.OfVirtual builder = Thread.ofVirtual();
        ThreadFactory threadFactory = builder.factory();
        Thread thread = threadFactory.newThread(() -> log.info("Hello from factory virtual thread!"));
        thread.start();
    }

    @Test
    void workingOperationSystemThreadsTest() {
        long endTime = runWorkingOperationSystemThreads();
        log.info("System tasks finished. Total time: {} ms", endTime);
    }

    @Test
    void workingVirtualThreadsTest() {
        long endTime = runWorkingVirtualThreads();
        log.info("Virtual tasks finished. Total time: {} ms", endTime);
    }

    @Test
    void workingCompareThreadsTest() {
        long sThreadsTime = runWorkingOperationSystemThreads();
        long vThreadsTime = runWorkingVirtualThreads();
        double efficiency = Util.efficiency(sThreadsTime, vThreadsTime);
        log.info("System time: \u001B[93m{}\u001B[0m ms, Virtual time: \u001B[92m{}\u001B[0m ms, Efficiency: \u001B[41m{}\u001B[0m X", sThreadsTime, vThreadsTime, efficiency);
    }

    long runWorkingOperationSystemThreads() {
        long startTime = System.currentTimeMillis();
        try (ExecutorService executor = Executors.newCachedThreadPool()) {
            runThread(executor);
        }
        return (System.currentTimeMillis() - startTime);
    }

    long runWorkingVirtualThreads() {
        long startTime = System.currentTimeMillis();
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            runThread(executor);
        }
        return (System.currentTimeMillis() - startTime);
    }

    private static void runThread(ExecutorService executor) {
        IntStream.range(0, NUMBER_OF_TASKS).forEach(i -> executor.submit(() -> {
            try {
                Thread.sleep(Duration.ofMillis(100));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            if (i % 100_000 == 0 && i != 0) {
                log.info("Tasks {} finished", i);
            }
        }));
    }
}
