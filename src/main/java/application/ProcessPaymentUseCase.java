package application;

public class ProcessPaymentUseCase {

	private final MetricsRegistry metricsRegistry;
	
	public ProcessPaymentUseCase(
			final MetricsRegistry metricsRegistry) {
		this.metricsRegistry = metricsRegistry;
	}
	
	public void execute(
			final boolean success) {
		this.metricsRegistry.increment("payment.total");
		if(success) {
			this.metricsRegistry.increment("payment.success");
		} else {
			this.metricsRegistry.increment("payment.failure");
		}		
	}
	
}
