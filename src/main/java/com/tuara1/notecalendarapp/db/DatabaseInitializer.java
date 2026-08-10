package com.tuara1.notecalendarapp.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {

    // Путь к файлу базы данных (создастся в корне проекта)
    private static final String DB_URL = "jdbc:sqlite:notecalendar.db";

    public static void initialize() {
        // SQL-запрос для создания таблицы категорий
        String createCategoriesTable = """
                CREATE TABLE IF NOT EXISTS categories (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL
                );
                """;

        // SQL-запрос для создания таблицы заметок
        String createNotesTable = """
                CREATE TABLE IF NOT EXISTS notes (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    title TEXT NOT NULL,
                    content TEXT,
                    date TEXT NOT NULL,
                    time TEXT,
                    reminder INTEGER DEFAULT 0,
                    reminder_time TEXT,
                    category_id INTEGER,
                    created_at TEXT DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY (category_id) REFERENCES categories(id)
                );
                """;

        // Подключаемся к БД и выполняем запросы
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {

            stmt.execute(createCategoriesTable);
            stmt.execute(createNotesTable);

            System.out.println("✅ Таблицы успешно созданы (или уже существуют).");

        } catch (SQLException e) {
            System.err.println("❌ Ошибка при создании таблиц: " + e.getMessage());
        }
    }
}