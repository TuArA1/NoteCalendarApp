package com.tuara1.notecalendarapp.db;

import com.tuara1.notecalendarapp.model.Note;
//import com.tuara1.notecalendarapp.model.NoteRepository;

import java.util.ArrayList;
import java.util.List;

public class InMemoryNoteRepository implements NoteRepository {
    private List<Note> notes = new ArrayList<>();
    private int nextId = 1;

    @Override
    public void addNote(Note note) {
        note.setId(nextId++);
        notes.add(note);
    }

    @Override
    public List<Note> getAllNotes() {
        return new ArrayList<>(notes);
    }

    @Override
    public List<Note> getNotesByDate(String date) {
        List<Note> resultNotes = new ArrayList<>();
        for (Note note : notes) {
            if (note.getDate() != null && note.getDate().equals(date)) {
                resultNotes.add(note);
            }
        }
        return resultNotes;
    }

    @Override
    public boolean deleteNote(int id) {
        return notes.removeIf(note -> note.getId() == id);
    }

    @Override
    public void updateNote(Note note) {
        int id = note.getId();
        for (int i = 0; i < notes.size(); i++) {
            Note existingNote = notes.get(i);
            if (existingNote.getId() == id) {
                existingNote.setTitle(note.getTitle());
                existingNote.setContent(note.getContent());
                existingNote.setDate(note.getDate());
                existingNote.setTime(note.getTime());
                existingNote.setReminder(note.isReminder());
                existingNote.setReminderTime(note.getReminderTime());
                existingNote.setCategoryId(note.getCategoryId());
                break;
            }
        }
    }
}

