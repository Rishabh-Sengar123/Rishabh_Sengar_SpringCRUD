package com.studentmgmt.repository;

import com.studentmgmt.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

/**
 * ┌──────────────────────────────────────────────────────────────┐
 * │  StudentRepositoryImpl  –  JDBC Implementation               │
 * └──────────────────────────────────────────────────────────────┘
 *
 * Implements StudentRepository using Spring's JdbcTemplate.
 * JdbcTemplate eliminates repetitive boilerplate (opening/closing
 * connections, try-catch for SQLExceptions, etc.) while keeping
 * SQL queries explicit and in our control – no ORM magic.
 *
 * @Repository  → tells Spring this is a data-access component and
 *               enables translation of SQL exceptions into Spring's
 *               DataAccessException hierarchy.
 */
@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private static final Logger log = LoggerFactory.getLogger(StudentRepositoryImpl.class);

    // JdbcTemplate is Spring's core helper for JDBC operations.
    // It is injected by Spring automatically (constructor injection).
    private final JdbcTemplate jdbcTemplate;

    public StudentRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // ── RowMapper ─────────────────────────────────────────────────────────────
    /**
     * A RowMapper converts a single ResultSet row into a Student object.
     * This lambda is equivalent to writing an anonymous class that implements
     * RowMapper<Student>.
     *
     * rs.getInt("id")      → reads the "id" column as an int
     * rs.getString("name") → reads the "name" column as a String
     */
    private final RowMapper<Student> studentRowMapper = (rs, rowNum) -> new Student(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("course")
    );

    // ── CREATE ────────────────────────────────────────────────────────────────

    /**
     * INSERT a new row and capture the auto-generated primary key.
     *
     * KeyHolder lets JdbcTemplate retrieve the generated ID after the INSERT,
     * so we can return the fully populated Student object to the caller.
     */
    @Override
    public Student save(Student student) {
        String sql = "INSERT INTO students (name, email, course) VALUES (?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            // Statement.RETURN_GENERATED_KEYS tells JDBC to return the new ID
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            return ps;
        }, keyHolder);

        // Extract the generated key and set it on the Student object
        Number generatedId = keyHolder.getKey();
        if (generatedId != null) {
            student.setId(generatedId.intValue());
        }

        log.debug("Saved student: {}", student);
        return student;
    }

    // ── READ (all) ────────────────────────────────────────────────────────────

    /**
     * SELECT * and map each row to a Student via our RowMapper.
     * Returns an empty list (never null) if the table is empty.
     */
    @Override
    public List<Student> findAll() {
        String sql = "SELECT id, name, email, course FROM students";
        List<Student> students = jdbcTemplate.query(sql, studentRowMapper);
        log.debug("findAll() returned {} students", students.size());
        return students;
    }

    // ── READ (by ID) ──────────────────────────────────────────────────────────

    /**
     * SELECT a single student by primary key.
     *
     * jdbcTemplate.query() returns a List; we take the first element if it
     * exists, otherwise return Optional.empty().  This is safer than
     * queryForObject() which throws an exception when no row is found.
     */
    @Override
    public Optional<Student> findById(int id) {
        String sql = "SELECT id, name, email, course FROM students WHERE id = ?";
        List<Student> results = jdbcTemplate.query(sql, studentRowMapper, id);
        return results.stream().findFirst();
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────

    /**
     * UPDATE an existing row.
     * jdbcTemplate.update() returns the number of rows affected.
     * We return true only if exactly one row was updated.
     */
    @Override
    public boolean update(int id, Student student) {
        String sql = "UPDATE students SET name = ?, email = ?, course = ? WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(sql,
                student.getName(),
                student.getEmail(),
                student.getCourse(),
                id);
        log.debug("update() id={} rowsAffected={}", id, rowsAffected);
        return rowsAffected > 0;
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    /**
     * DELETE a row by primary key.
     * Returns true if the student existed and was deleted.
     */
    @Override
    public boolean deleteById(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        int rowsAffected = jdbcTemplate.update(sql, id);
        log.debug("deleteById() id={} rowsAffected={}", id, rowsAffected);
        return rowsAffected > 0;
    }
}
