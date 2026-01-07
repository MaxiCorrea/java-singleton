package application;

public interface MetricsRegistry {

	void increment(String metricName);

	long getCount(String metricName);
}
