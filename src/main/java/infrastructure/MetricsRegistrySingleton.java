package infrastructure;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import application.MetricsRegistry;

public final class MetricsRegistrySingleton implements MetricsRegistry {

	private final Map<String, AtomicInteger> counters;
	
	private MetricsRegistrySingleton() {
		this.counters = new ConcurrentHashMap<>();
	}
	
	// Holder Idiom (JVM lock Initialization)
	private static class MetricsRegistryHolder {
		private static final MetricsRegistrySingleton INSTANCE = 
				new MetricsRegistrySingleton();
	}
	
	public static MetricsRegistrySingleton getInstance() {
		return MetricsRegistryHolder.INSTANCE;
	}
	
	@Override
	public void increment(
			final String metricName) {
		counters.computeIfAbsent(metricName, 
				k -> new AtomicInteger(0)).incrementAndGet();
	}

	@Override
	public long getCount(String metricName) {
		return counters.getOrDefault(metricName, 
				new AtomicInteger(0)).get();
	}

}
