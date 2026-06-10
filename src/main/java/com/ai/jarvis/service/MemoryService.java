package com.ai.jarvis.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class MemoryService {

    private static final String DB_URL =
            "jdbc:sqlite:jarvis.db";

    @PostConstruct
    public void init() {

        try (
                Connection connection =
                        DriverManager.getConnection(DB_URL);

                Statement statement =
                        connection.createStatement()
        ) {

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS memories(
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        key_name TEXT UNIQUE,
                        value TEXT,
                        created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                        updated_at DATETIME DEFAULT CURRENT_TIMESTAMP
                    )
                    """);

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }

    public void saveMemory(
            String key,
            String value
    ) {

        String sql = """
                INSERT OR REPLACE
                INTO memories(key_name,value)
                VALUES(?,?)
                """;

        try (
                Connection connection =
                        DriverManager.getConnection(DB_URL);

                PreparedStatement ps =
                        connection.prepareStatement(sql)
        ) {

            ps.setString(1, key);
            ps.setString(2, value);

            ps.executeUpdate();

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }

    public String getMemory(
            String key
    ) {

        String sql =
                "SELECT value FROM memories WHERE key_name=?";

        try (
                Connection connection =
                        DriverManager.getConnection(DB_URL);

                PreparedStatement ps =
                        connection.prepareStatement(sql)
        ) {

            ps.setString(1, key);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                return rs.getString("value");
            }

            return null;

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }

    public List<String> getAllMemories() {

        List<String> result =
                new ArrayList<>();

        String sql =
                "SELECT key_name,value FROM memories";

        try (
                Connection connection =
                        DriverManager.getConnection(DB_URL);

                Statement statement =
                        connection.createStatement();

                ResultSet rs =
                        statement.executeQuery(sql)
        ) {

            while (rs.next()) {

                result.add(
                        rs.getString("key_name")
                                + " = "
                                + rs.getString("value")
                );
            }

            return result;

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }

    public void deleteMemory(String key) {

        String sql =
                "DELETE FROM memories WHERE key_name=?";

        try (
                Connection connection =
                        DriverManager.getConnection(DB_URL);

                PreparedStatement ps =
                        connection.prepareStatement(sql)
        ) {

            ps.setString(1, key);

            ps.executeUpdate();

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }
}