package lec3.example.LibrarySystem.repositories;

import lec3.example.LibrarySystem.entities.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookRepository extends JpaRepository<BookEntity, Long> {

    //  Find books by title
    List<BookEntity> findByTitleContainingIgnoreCase(String title);

    //  Find books published after a date
    List<BookEntity> findByPublishedDateAfter(LocalDate date);

    //  Find books by author ID
    List<BookEntity> findByAuthorId(Long authorId);
}