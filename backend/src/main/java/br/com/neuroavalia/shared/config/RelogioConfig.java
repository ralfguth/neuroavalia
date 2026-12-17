package br.com.neuroavalia.shared.config;

import java.time.Clock;

import jakarta.enterprise.inject.Produces;
import jakarta.inject.Singleton;

@Singleton
public class RelogioConfig {

	@Produces
	@Singleton
	public Clock clock() {
		return Clock.systemUTC();
	}
}
