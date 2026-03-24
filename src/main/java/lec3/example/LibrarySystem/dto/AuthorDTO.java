package lec3.example.LibrarySystem.dto;


import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthorDTO {

    private Long id;

    private String name;

    // Instead of full BookEntity → only IDs
    private List<Long> bookIds;
}
