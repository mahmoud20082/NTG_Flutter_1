package com.sms.sms_backend.core.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class AppStateService {

    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public AppStateService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    public void ensureTableExists() {
        try {
            jdbcTemplate.execute("""
                    CREATE TABLE App_State (
                        state_key VARCHAR(100) PRIMARY KEY,
                        state_json TEXT NOT NULL,
                        updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                    )
                    """);
        } catch (DataAccessException ignored) {
            // The table already exists in normal runs.
        }
    }

    public Map<String, Object> loadAll() {
        Map<String, Object> state = new LinkedHashMap<>();
        jdbcTemplate.query("SELECT state_key, state_json FROM App_State", (rs) -> {
            String key = rs.getString("state_key");
            String json = rs.getString("state_json");
            state.put(key, parseJson(json));
        });
        return state;
    }

    public Object load(String key) {
        return jdbcTemplate.query(
                "SELECT state_json FROM App_State WHERE state_key = ?",
                (rs) -> rs.next() ? parseJson(rs.getString("state_json")) : null,
                key);
    }

    public void save(String key, Object value) {
        String json = toJson(value);
        jdbcTemplate.update("""
                INSERT INTO App_State (state_key, state_json, updated_at)
                VALUES (?, ?, CURRENT_TIMESTAMP)
                ON CONFLICT (state_key)
                DO UPDATE SET state_json = EXCLUDED.state_json, updated_at = CURRENT_TIMESTAMP
                """, key, json);
    }

    public void delete(String key) {
        jdbcTemplate.update("DELETE FROM App_State WHERE state_key = ?", key);
    }

    private Object parseJson(String json) {
        try {
            return objectMapper.readValue(json, Object.class);
        } catch (JsonProcessingException ex) {
            return json;
        }
    }

    private String toJson(Object value) {
        try {
            return objectMapper.writeValueAsString(value);
        } catch (JsonProcessingException ex) {
            throw new IllegalArgumentException("Could not serialize app state", ex);
        }
    }
}
