package com.library.EnterpriseLibrary.Services;

import com.library.EnterpriseLibrary.Entities.BookEntity;
import com.library.EnterpriseLibrary.Repositories.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    BookRepository bookRepository;

    BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public List<BookEntity> getAllBooks(){
        return bookRepository.findAll();
    }

    public BookEntity createBook(BookEntity bookEntity){
        return bookRepository.save(bookEntity);
    }

    public BookEntity getBookById(Long Id){
        return bookRepository.getBookEntityById(Id);
    }

    public BookEntity editBookById(Long Id, BookEntity bookEntity) {
        BookEntity book = bookRepository.getBookEntityById(Id);
        book.setTitle(bookEntity.getTitle());
        book.setAuthor(bookEntity.getAuthor());
        return bookRepository.save(book);
    }
}
