package com.example.bookapi.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.bookapi.dto.BookRequestDto;
import com.example.bookapi.dto.BookResponseDto;
import com.example.bookapi.model.Book;
import com.example.bookapi.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    // Map entity -> dto
    private BookResponseDto toDto(Book b) {
        BookResponseDto d = new BookResponseDto();
        d.setId(b.getId());
        d.setTitle(b.getTitle());
        d.setAuthor(b.getAuthor());
        d.setPages(b.getPages());
        return d;
    }

    // Map dto -> entity (for create)
    private Book fromDto(BookRequestDto dto) {
        Book b = new Book();
        b.setTitle(dto.getTitle());
        b.setAuthor(dto.getAuthor());
        b.setPages(dto.getPages());
        return b;
    }

    public List<BookResponseDto> findAll() {
        return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public BookResponseDto findById(Long id) {
        return repo.findById(id).map(this::toDto).orElse(null);
    }

    public BookResponseDto create(BookRequestDto dto) {
        Book saved = repo.save(fromDto(dto));
        return toDto(saved);
    }

    public BookResponseDto update(Long id, BookRequestDto dto) {
        return repo.findById(id).map(existing -> {
            existing.setTitle(dto.getTitle());
            existing.setAuthor(dto.getAuthor());
            existing.setPages(dto.getPages());
            return toDto(repo.save(existing));
        }).orElse(null);
    }

    public boolean delete(Long id) {
        return repo.findById(id).map(e -> { repo.deleteById(id); return true; }).orElse(false);
    }
}
