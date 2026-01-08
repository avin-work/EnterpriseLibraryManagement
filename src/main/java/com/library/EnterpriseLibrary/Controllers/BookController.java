package com.library.EnterpriseLibrary.Controllers;

import com.library.EnterpriseLibrary.Entities.BookEntity;
import com.library.EnterpriseLibrary.Entities.UserEntity;
import com.library.EnterpriseLibrary.Repositories.UserRepository;
import com.library.EnterpriseLibrary.Services.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BookController {

    BookService bookService;
    UserRepository userRepository;

    BookController(BookService bookService, UserRepository userRepository){
        this.bookService = bookService;
        this.userRepository = userRepository;
    }

    @PostMapping("/books")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BookEntity> createBooks(@RequestBody BookEntity bookEntity){
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.createBook(bookEntity));
    }

    @GetMapping("/books")
    @PreAuthorize("hasAnyRole('ADMIN', 'MEMBER')")
    public ResponseEntity<List<BookEntity>> getAllBooks(){
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/{Id}")
    public ResponseEntity<BookEntity> getBookById(@PathVariable Long Id){
        return ResponseEntity.status(HttpStatus.OK).body(bookService.getBookById(Id));
    }

    @GetMapping("/users/me")
    public ResponseEntity<UserEntity> getCurrentUser() {
        String username = org.springframework.security.core.context.SecurityContextHolder
                .getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

}
