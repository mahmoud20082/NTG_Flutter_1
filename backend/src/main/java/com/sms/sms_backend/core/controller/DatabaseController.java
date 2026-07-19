package com.sms.sms_backend.core.controller;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Blob;
import java.sql.Clob;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api/database")
public class DatabaseController {

    private static final Pattern SAFE_TABLE_NAME = Pattern.compile("[A-Z0-9_]+");

    private final JdbcTemplate jdbcTemplate;

    public DatabaseController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
        return Map.of(
                "connected", Integer.valueOf(1).equals(result),
                "database", "PostgreSQL",
                "message", "Backend is connected to the database");
    }

    @GetMapping("/tables")
    public List<String> tables() {
        return findTableNames();
    }

    @GetMapping("/all")
    public Map<String, List<Map<String, Object>>> allData(
            @RequestParam(defaultValue = "1000") int limit) {
        int safeLimit = sanitizeLimit(limit);
        Map<String, List<Map<String, Object>>> database = new LinkedHashMap<>();
        for (String tableName : findTableNames()) {
            database.put(tableName, readTable(tableName, safeLimit));
        }
        return database;
    }

    @GetMapping("/{tableName}")
    public List<Map<String, Object>> tableData(
            @PathVariable String tableName,
            @RequestParam(defaultValue = "1000") int limit) {
        String normalizedTableName = normalizeExistingTableName(tableName);
        return readTable(normalizedTableName, sanitizeLimit(limit));
    }

    private List<String> findTableNames() {
        return jdbcTemplate.queryForList(
                "SELECT table_name FROM information_schema.tables WHERE table_schema = 'public' ORDER BY table_name",
                String.class);
    }

    private String normalizeExistingTableName(String tableName) {
        String normalized = tableName.toLowerCase();
        if (!SAFE_TABLE_NAME.matcher(tableName.toUpperCase()).matches()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid table name");
        }

        try {
            String existing = jdbcTemplate.queryForObject(
                    "SELECT table_name FROM information_schema.tables WHERE table_schema = 'public' AND table_name = ?",
                    String.class,
                    normalized);
            if (existing != null) {
                return existing;
            }
        } catch (EmptyResultDataAccessException ignored) {
            // The 404 below is clearer for API consumers.
        }

        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Table not found");
    }

    private List<Map<String, Object>> readTable(String tableName, int limit) {
        return jdbcTemplate.query(
                "SELECT * FROM " + tableName + " LIMIT " + limit,
                (resultSet, rowNum) -> mapRow(resultSet));
    }

    private int sanitizeLimit(int limit) {
        if (limit < 1) {
            return 1;
        }
        return Math.min(limit, 5000);
    }

    private Map<String, Object> mapRow(ResultSet resultSet) throws SQLException {
        ResultSetMetaData metaData = resultSet.getMetaData();
        Map<String, Object> row = new LinkedHashMap<>();
        for (int column = 1; column <= metaData.getColumnCount(); column++) {
            String columnName = metaData.getColumnLabel(column);
            row.put(columnName, normalizeValue(resultSet.getObject(column)));
        }
        return row;
    }

    private Object normalizeValue(Object value) throws SQLException {
        if (value instanceof Clob clob) {
            return clob.getSubString(1, Math.toIntExact(clob.length()));
        }
        if (value instanceof Blob blob) {
            return Map.of("type", "BLOB", "length", blob.length());
        }
        if (value instanceof Timestamp timestamp) {
            LocalDateTime dateTime = timestamp.toLocalDateTime();
            return dateTime.toString();
        }
        return value;
    }
}
