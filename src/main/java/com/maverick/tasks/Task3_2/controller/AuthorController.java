package com.maverick.tasks.Task3_2.controller;

import com.maverick.tasks.Task3_2.dtos.AuthorDTO;
import com.maverick.tasks.Task3_2.services.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping("/createAuthor")
    public ResponseEntity<AuthorDTO> createAuthor(@Valid @RequestBody AuthorDTO authorDTO)
    {
        return ResponseEntity.ok(authorService.createAuthor(authorDTO));
    }

    @GetMapping("/getAllAuthors")
    public ResponseEntity<List<AuthorDTO>> getAllAuthors()
    {
        return ResponseEntity.ok(authorService.getAuthors());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuthorDTO> getAuthorById(@PathVariable Long id)
    {
        return ResponseEntity.ok(authorService.getAuthorById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorDTO> updateAuthor(@PathVariable Long id, @Valid @RequestBody AuthorDTO authorDTO)
    {
        return ResponseEntity.ok(authorService.updateAuthor(id,authorDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> delete(@PathVariable Long id) {
        return ResponseEntity.ok(authorService.deleteAuthor(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<AuthorDTO>> findByName(@RequestParam String name) {
        return ResponseEntity.ok(authorService.findAuthorsByName(name));
    }


}
