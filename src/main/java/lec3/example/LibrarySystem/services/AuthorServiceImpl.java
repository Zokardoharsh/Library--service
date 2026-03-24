package lec3.example.LibrarySystem.services;

import lec3.example.LibrarySystem.dto.AuthorDTO;
import lec3.example.LibrarySystem.entities.AuthorEntity;
import lec3.example.LibrarySystem.entities.BookEntity;
import lec3.example.LibrarySystem.repositories.AuthorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final ModelMapper modelMapper;

    public AuthorServiceImpl(AuthorRepository authorRepository, ModelMapper modelMapper) {
        this.authorRepository = authorRepository;
        this.modelMapper = modelMapper;
    }

    //  Create
    @Override
    public AuthorDTO createAuthor(AuthorDTO dto) {
        AuthorEntity author = new AuthorEntity();
        author.setName(dto.getName());

        AuthorEntity saved = authorRepository.save(author);
        return convertToDTO(saved);
    }

    //  Get by ID
    @Override
    public AuthorDTO getAuthorById(Long id) {
        AuthorEntity author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        return convertToDTO(author);
    }

    //  Get All
    @Override
    public List<AuthorDTO> getAllAuthors() {
        return authorRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    //  Update
    @Override
    public AuthorDTO updateAuthor(Long id, AuthorDTO dto) {
        AuthorEntity author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));

        author.setName(dto.getName());

        return convertToDTO(authorRepository.save(author));
    }

    //  Delete
    @Override
    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }

    //  Search
    @Override
    public List<AuthorDTO> searchAuthorsByName(String name) {
        return authorRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    //  Convert Entity → DTO
    private AuthorDTO convertToDTO(AuthorEntity entity) {
        AuthorDTO dto = modelMapper.map(entity, AuthorDTO.class);

        if (entity.getBooks() != null) {
            dto.setBookIds(
                    entity.getBooks()
                            .stream()
                            .map(BookEntity::getId)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }
}

