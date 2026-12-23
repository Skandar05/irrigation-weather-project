package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.Services.ProgrammeArrosageService;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class IrrigationServiceApplicationTests {

	@Autowired
	private ProgrammeArrosageService programmeArrosageService;

	@Test
	void contextLoads() {
	}

	@Test
	void canGetWeatherPrevisionsThroughServiceFeignAndEureka() {
		var forecasts = programmeArrosageService.getPrevisionsMeteo(1L);

		assertFalse(forecasts.isEmpty());
		assertNotNull(forecasts.get(0).getDate());
		assertEquals(1L, forecasts.get(0).getStationId());
	}
}
