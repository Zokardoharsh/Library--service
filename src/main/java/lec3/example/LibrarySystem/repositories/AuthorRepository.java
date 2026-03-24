package lec3.example.LibrarySystem.repositories;


import lec3.example.LibrarySystem.entities.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<AuthorEntity, Long> {

    // 🔍 Find authors by name (partial match)
    List<AuthorEntity> findByNameContainingIgnoreCase(String name);
}
