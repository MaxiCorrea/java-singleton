package infrastructure;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;

class MetricsRegistrySingletonConcurrentTest {

	@Test
	void shouldBeThreadSafe() throws InterruptedException {
		MetricsRegistrySingleton metricsRegistry = MetricsRegistrySingleton.getInstance();
		
		int threads = 20;
		ExecutorService executor = Executors.newFixedThreadPool(threads);
		Runnable task = () -> metricsRegistry.increment("concurrent.metric");
		
		for(int i = 0; i < 1000; ++i) {
			executor.submit(task);
		}
		
		executor.shutdown();
		executor.awaitTermination(5, TimeUnit.SECONDS);
		assertEquals(1000, metricsRegistry.getCount("concurrent.metric"));
	}

}
