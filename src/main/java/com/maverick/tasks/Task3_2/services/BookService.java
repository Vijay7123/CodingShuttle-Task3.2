package com.maverick.tasks.Task3_2.services;

import com.maverick.tasks.Task3_2.dtos.BookDTO;
import com.maverick.tasks.Task3_2.entities.AuthorEntity;
import com.maverick.tasks.Task3_2.entities.BookEntity;
import com.maverick.tasks.Task3_2.exceptions.AuthorNotFoundException;
import com.maverick.tasks.Task3_2.exceptions.BookNotFoundException;
import com.maverick.tasks.Task3_2.repositories.AuthorEntityRepository;
import com.maverick.tasks.Task3_2.repositories.BookEntityRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookService {

   private final BookEntityRepository  bookRepository;
   private final AuthorEntityRepository authorRepository;

   // creating a book [POST]
   public BookDTO  createBook(BookDTO bookDTO)
   {
       AuthorEntity author = authorRepository.findById(bookDTO.getAuthorId())
               .orElseThrow(()-> new AuthorNotFoundException("Author not found with this id:"+bookDTO.getAuthorId()));

       BookEntity book = BookEntity.builder()
               .title(bookDTO.getTitle())
               .price(bookDTO.getPrice())
               .publishedDate(bookDTO.getPublishedDate())
               .author(author)
               .build();
       return mapToDto(bookRepository.save(book));

   }
   // get all books [GET]
   public List<BookDTO> getAllBooks()
   {
       return bookRepository.findAll()
               .stream()
               .map(this::mapToDto)
               .toList();
   }

   // get a book by id [GET]
   public BookDTO getBookById(Long id)
   {
       BookEntity book = bookRepository.findById(id)
               .orElseThrow(()-> new BookNotFoundException("Book not found with this id:"+id));

       return mapToDto(book);
   }

   // update a book [PUT/PATCH]
   public BookDTO updateBook(Long id,BookDTO bookDTO)
   {
       BookEntity book = bookRepository.findById(id)
               .orElseThrow(()-> new BookNotFoundException("Book not found with this id:"+id));

       AuthorEntity author = authorRepository.findById(bookDTO.getAuthorId())
               .orElseThrow(()-> new AuthorNotFoundException("Author not found with this id:"+bookDTO.getAuthorId()));

       book.setTitle(bookDTO.getTitle());
       book.setPrice(bookDTO.getPrice());
       book.setPublishedDate(bookDTO.getPublishedDate());
       book.setAuthor(author);

       return mapToDto(bookRepository.save(book));
   }
   // delete a book [DELETE]
   public Boolean deleteBook(Long id)
   {
       boolean isBookExist = bookRepository.existsById(id);
       if(!isBookExist)
           throw new BookNotFoundException("Book not found with this id:"+id);
       bookRepository.deleteById(id);
       return true;
   }

    // ---------------- SEARCH BY TITLE ----------------
    public List<BookDTO> findBooksByTitle(String title) {
        List<BookEntity> books = bookRepository.findByTitleContainingIgnoreCase(title);
        if (books.isEmpty()) {
            throw new BookNotFoundException("No books found with title: " + title);
        }
        return books.stream().map(this::mapToDto).toList();
    }

    // ---------------- PUBLISHED AFTER DATE ----------------
    public List<BookDTO> findBooksPublishedAfter(LocalDateTime date) {
        List<BookEntity> books = bookRepository.findByPublishedDateAfter(date);
        if (books.isEmpty()) {
            throw new BookNotFoundException("No books published after: " + date);
        }
        return books.stream().map(this::mapToDto).toList();
    }

    // ---------------- BOOKS BY AUTHOR ----------------
    public List<BookDTO> getBooksByAuthor(Long authorId) {

        AuthorEntity author = authorRepository.findById(authorId)
                .orElseThrow(() ->
                        new AuthorNotFoundException("Author not found with id: " + authorId)
                );

        if (author.getBooks().isEmpty()) {
            throw new BookNotFoundException("No books found for author id: " + authorId);
        }

        return author.getBooks()
                .stream()
                .map(this::mapToDto)
                .toList();
    }

   // mapped function and utility function of BookService class.
    private BookDTO mapToDto(BookEntity entity) {

       return BookDTO.builder()
               .id(entity.getId())
               .title(entity.getTitle())
               .price(entity.getPrice())
               .publishedDate(entity.getPublishedDate())
               .authorId(entity.getAuthor().getId())
               .build();
    }

}
