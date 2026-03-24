package lec3.example.LibrarySystem.services;


import lec3.example.LibrarySystem.dto.BookDTO;

import java.time.LocalDate;
import java.util.List;

public interface BookService {

    BookDTO createBook(BookDTO dto);

    BookDTO getBookById(Long id);

    List<BookDTO> getAllBooks();

    BookDTO updateBook(Long id, BookDTO dto);

    void deleteBook(Long id);

    List<BookDTO> searchBooksByTitle(String title);

    List<BookDTO> getBooksAfterDate(LocalDate date);

    List<BookDTO> getBooksByAuthor(Long authorId);
}
