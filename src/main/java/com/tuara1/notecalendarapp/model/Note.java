package com.tuara1.notecalendarapp.model;

public class Note {
    private int id;
    private String title;
    private String content;
    private String date;       // ISO: YYYY-MM-DD
    private String time;       // HH:mm
    private boolean reminder;  // true, если есть напоминание
    private String reminderTime; // YYYY-MM-DD HH:mm
    private int categoryId;
    private String createdAt;

    // Конструктор для создания новой заметки (без ID)
    public Note(String title, String content, String date, String time, boolean reminder, String reminderTime, int categoryId) {
        this.title = title;
        this.content = content;
        this.date = date;
        this.time = time;
        this.reminder = reminder;
        this.reminderTime = reminderTime;
        this.categoryId = categoryId;
    }

    // Конструктор для загрузки из БД (с ID)
    public Note(int id, String title, String content, String date, String time, boolean reminder, String reminderTime, int categoryId, String createdAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.date = date;
        this.time = time;
        this.reminder = reminder;
        this.reminderTime = reminderTime;
        this.categoryId = categoryId;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public boolean isReminder() {
        return reminder;
    }

    public void setReminder(boolean reminder) {
        this.reminder = reminder;
    }

    public String getReminderTime() {
        return reminderTime;
    }

    public void setReminderTime(String reminderTime) {
        this.reminderTime = reminderTime;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
