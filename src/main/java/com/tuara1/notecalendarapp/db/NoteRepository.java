package com.tuara1.notecalendarapp.db;

import com.tuara1.notecalendarapp.model.Note;

import java.util.List;

public interface NoteRepository {

    void addNote(Note note);// добавление новой заметки

    List<Note> getAllNotes();

    List<Note> getNotesByDate(String date);

    boolean deleteNote(int id);

    void updateNote(Note note);

}
