package com.tuara1.notecalendarapp.service;

import com.tuara1.notecalendarapp.db.NoteRepository;
import com.tuara1.notecalendarapp.model.Note;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class NoteService {
    private NoteRepository repository;

    public NoteService(NoteRepository repository){ // Конструктор для внедрения зависимости
        this.repository = repository;
    }

    public void addNote(Note note){
//        if(note.getTitle() == null || note.getTitle().isEmpty()){ // ДОбавить проверку на null и сделать try catch
//
//        }
    }


    public List<Note> getAllNotes(){
        return repository.getAllNotes();
    }

    public List<Note> getNotesByDate(String date){ //добавить проверку формата даты
        return repository.getNotesByDate(date);
    }

    public boolean deleteNote(int id){ // Добавить логирование?
        return repository.deleteNote(id);
    }

    public void updateNote(Note note){
        //добавить проверку на наличие обязательных полей (например, заголовок не пустой, дата корректна)

    }

    public List<Note> getTodayNotes(){ // Получает сегодняшнюю дату
       String today = LocalDate.now().toString(); // Можно поменять на LocalDateTime
        return repository.getNotesByDate(today);
    }
}
