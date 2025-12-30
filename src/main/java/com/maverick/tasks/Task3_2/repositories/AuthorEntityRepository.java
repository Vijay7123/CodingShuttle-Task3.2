package com.maverick.tasks.Task3_2.repositories;

import com.maverick.tasks.Task3_2.entities.AuthorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorEntityRepository extends JpaRepository<AuthorEntity, Long> {

    List<AuthorEntity> findByNameContainingIgnoreCase(String name);
}