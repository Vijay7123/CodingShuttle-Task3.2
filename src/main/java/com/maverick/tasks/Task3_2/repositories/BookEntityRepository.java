package com.maverick.tasks.Task3_2.repositories;

import com.maverick.tasks.Task3_2.entities.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BookEntityRepository extends JpaRepository<BookEntity, Long> {

    // find the book by title
    List<BookEntity> findByTitleContainingIgnoreCase(String title);

    // find the list of books after a particular date given by the user.
    List<BookEntity> findByPublishedDateAfter(LocalDateTime publishedDate);

}