package com.example.management.library.service;

import com.example.management.library.entity.Book;
import com.example.management.library.entity.Member;
import com.example.management.library.repository.BookRepository;
import com.example.management.library.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibraryService {
    
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public Book issueBook(Long bookId, Long memberId) {
        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> new RuntimeException("Book not found"));
        Member member = memberRepository.findById(memberId)
            .orElseThrow(() -> new RuntimeException("Member not found"));
            
        book.setBorrowedBy(member);
        return bookRepository.save(book);
    }

    @Transactional
    public Book returnBook(Long bookId) {
        Book book = bookRepository.findById(bookId)
            .orElseThrow(() -> new RuntimeException("Book not found"));
            
        book.setBorrowedBy(null);
        return bookRepository.save(book);
    }

    public List<Book> viewAllBooks() {
        return bookRepository.findAll();
    }

    public List<Book> viewBooksByAuthor(Long authorId) {
        return bookRepository.findByAuthorsId(authorId);
    }
}
