package infrastructure;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import application.MetricsRegistry;

class MetricsRegistrySingletonTest {

	@Test
	void shouldReturnSameInstance() {
		MetricsRegistry first = MetricsRegistrySingleton.getInstance();
		MetricsRegistry second = MetricsRegistrySingleton.getInstance();
		assertNotNull(first);
		assertNotNull(second);
		assertSame(first, second);
	}

}
