package application;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class ProcessPaymentUseCaseTest {

	@Test
	void shouldRecordPaymentMetrics() {
		MetricsRegistry registry = Mockito.mock(MetricsRegistry.class);
		ProcessPaymentUseCase usecase = new ProcessPaymentUseCase(registry);
		usecase.execute(true);
		usecase.execute(false);
		verify(registry, times(2)).increment("payment.total");
		verify(registry, times(1)).increment("payment.success");
		verify(registry, times(1)).increment("payment.failure");
		verifyNoMoreInteractions(registry);
	}

}
