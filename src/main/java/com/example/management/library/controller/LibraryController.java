package com.example.management.library.controller;

import com.example.management.library.entity.Book;
import com.example.management.library.service.LibraryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/library")
@RequiredArgsConstructor
public class LibraryController {
    private final LibraryService libraryService;

    @PostMapping("/issue")
    public String issueBook(@RequestParam Long bookId, @RequestParam Long memberId) {
        libraryService.issueBook(bookId, memberId);
        return "Book " + bookId + " issued to Member " + memberId;
    }

    @PostMapping("/return")
    public String returnBook(@RequestParam Long bookId) {
        libraryService.returnBook(bookId);
        return "Book " + bookId + " returned successfully.";
    }

    @GetMapping("/books")
    public List<String> viewAllBooks() {
        return libraryService.viewAllBooks().stream()
                .map(Book::getTitle)
                .collect(Collectors.toList());
    }

    @GetMapping("/books/author/{authorId}")
    public List<String> viewBooksByAuthor(@PathVariable Long authorId) {
        return libraryService.viewBooksByAuthor(authorId).stream()
                .map(Book::getTitle)
                .collect(Collectors.toList());
    }
}
