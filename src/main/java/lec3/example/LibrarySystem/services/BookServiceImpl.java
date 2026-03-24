package lec3.example.LibrarySystem.services;

import lec3.example.LibrarySystem.dto.BookDTO;
import lec3.example.LibrarySystem.entities.AuthorEntity;
import lec3.example.LibrarySystem.entities.BookEntity;
import lec3.example.LibrarySystem.repositories.AuthorRepository;
import lec3.example.LibrarySystem.repositories.BookRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final ModelMapper modelMapper;

    public BookServiceImpl(BookRepository bookRepository,
                           AuthorRepository authorRepository,
                           ModelMapper modelMapper) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.modelMapper = modelMapper;
    }

    //  Create
    @Override
    public BookDTO createBook(BookDTO dto) {

        BookEntity book = new BookEntity();
        book.setTitle(dto.getTitle());
        book.setPublishedDate(dto.getPublishedDate());

        if (dto.getAuthorId() != null) {
            AuthorEntity author = authorRepository.findById(dto.getAuthorId())
                    .orElseThrow(() -> new RuntimeException("Author not found"));
            book.setAuthor(author);
        }

        return convertToDTO(bookRepository.save(book));
    }

    //  Get by ID
    @Override
    public BookDTO getBookById(Long id) {
        BookEntity book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        return convertToDTO(book);
    }

    //  Get All
    @Override
    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    //  Update
    @Override
    public BookDTO updateBook(Long id, BookDTO dto) {
        BookEntity book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setTitle(dto.getTitle());
        book.setPublishedDate(dto.getPublishedDate());

        if (dto.getAuthorId() != null) {
            AuthorEntity author = authorRepository.findById(dto.getAuthorId())
                    .orElseThrow(() -> new RuntimeException("Author not found"));
            book.setAuthor(author);
        }

        return convertToDTO(bookRepository.save(book));
    }

    //  Delete
    @Override
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    //  Search by title
    @Override
    public List<BookDTO> searchBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    //  Books after date
    @Override
    public List<BookDTO> getBooksAfterDate(LocalDate date) {
        return bookRepository.findByPublishedDateAfter(date)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    //  Books by author
    @Override
    public List<BookDTO> getBooksByAuthor(Long authorId) {
        return bookRepository.findByAuthorId(authorId)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    //  Convert Entity → DTO
    private BookDTO convertToDTO(BookEntity entity) {
        BookDTO dto = modelMapper.map(entity, BookDTO.class);

        if (entity.getAuthor() != null) {
            dto.setAuthorId(entity.getAuthor().getId());
        }

        return dto;
    }
}