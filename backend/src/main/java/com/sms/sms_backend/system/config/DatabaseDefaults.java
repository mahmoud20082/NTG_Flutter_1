package com.sms.sms_backend.system.config;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DatabaseDefaults {

    private static final Logger log = LoggerFactory.getLogger(DatabaseDefaults.class);
    private final JdbcTemplate jdbcTemplate;

    public DatabaseDefaults(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Long defaultGradeId() {
        try {
            return findOrCreate(
                    "SELECT MIN(grade_id) FROM School_Grades",
                    "INSERT INTO School_Grades (grade_id, grade_name, description) VALUES (nextval('seq_school_grades'), 'Default Grade', 'Created by Spring Boot') ON CONFLICT DO NOTHING",
                    "SELECT MIN(grade_id) FROM School_Grades");
        } catch (Exception ex) {
            log.warn("Could not resolve default grade: {}", ex.getMessage());
            return null;
        }
    }

    public Long defaultTermId() {
        try {
            return findOrCreate(
                    "SELECT MIN(term_id) FROM Academic_Terms",
                    "INSERT INTO Academic_Terms (term_id, academic_year, semester_name, status) VALUES (nextval('seq_terms'), '2026', 'Default Term', 'ACTIVE') ON CONFLICT DO NOTHING",
                    "SELECT MIN(term_id) FROM Academic_Terms");
        } catch (Exception ex) {
            log.warn("Could not resolve default term: {}", ex.getMessage());
            return null;
        }
    }

    private Long findOrCreate(String selectBefore, String insertSql, String selectAfter) {
        Long id = jdbcTemplate.queryForObject(selectBefore, Long.class);
        if (id != null) {
            return id;
        }
        jdbcTemplate.update(insertSql);
        return jdbcTemplate.queryForObject(selectAfter, Long.class);
    }
}
