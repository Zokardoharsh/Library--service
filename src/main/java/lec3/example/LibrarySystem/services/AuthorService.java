package lec3.example.LibrarySystem.services;


import lec3.example.LibrarySystem.dto.AuthorDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface AuthorService {

    AuthorDTO createAuthor(AuthorDTO dto);

    AuthorDTO getAuthorById(Long id);

    List<AuthorDTO> getAllAuthors();

    AuthorDTO updateAuthor(Long id, AuthorDTO dto);

    void deleteAuthor(Long id);

    List<AuthorDTO> searchAuthorsByName(String name);
}
