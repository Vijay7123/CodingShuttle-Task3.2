package com.maverick.tasks.Task3_2.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private Double price;
    private LocalDateTime publishedDate;

    @ManyToOne // owner because the author id is a primary key in author entity but here it is a foreign key.
    @JoinColumn(name = "author_id")
    private AuthorEntity author;
}
