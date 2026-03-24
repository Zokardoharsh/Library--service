package lec3.example.LibrarySystem.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookDTO {

    private Long id;

    private String title;

    private LocalDate publishedDate;

    // Instead of full AuthorEntity → only ID
    private Long authorId;
}
