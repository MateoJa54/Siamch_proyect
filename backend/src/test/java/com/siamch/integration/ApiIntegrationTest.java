package com.siamch.integration;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ApiIntegrationTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper mapper;

    @Test
    void shouldRunMainFlow() throws Exception {
        String stationPayload = """
                {"name":"Estacion Norte","location":"Rio A","strategyKey":"THRESHOLD"}
                """;

        String stationResponse = mockMvc.perform(post("/api/stations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(stationPayload))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        JsonNode station = mapper.readTree(stationResponse);
        String stationId = station.get("id").asText();

        String readingPayload = """
                {
                  "stationId":"%s",
                  "timestamp":"%s",
                  "ph":9.1,
                  "temperature":22.5,
                  "turbidity":1.2,
                  "dissolvedOxygen":6.1,
                  "conductivity":220,
                  "tds":160,
                  "freeChlorine":0.5
                }
                """.formatted(stationId, Instant.now().toString());

        mockMvc.perform(post("/api/readings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(readingPayload))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/alerts").param("stationId", stationId))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/dashboard/summary"))
                .andExpect(status().isOk());
    }
}
