package com.maverick.tasks.Task3_2.services;

import com.maverick.tasks.Task3_2.dtos.AuthorDTO;
import com.maverick.tasks.Task3_2.entities.AuthorEntity;
import com.maverick.tasks.Task3_2.exceptions.AuthorNotFoundException;
import com.maverick.tasks.Task3_2.repositories.AuthorEntityRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthorService {

    private final AuthorEntityRepository authorRepository;

    // create a new author [POST]
    public AuthorDTO createAuthor(AuthorDTO authorDTO)
    {
        AuthorEntity author = AuthorEntity.builder()
                .name(authorDTO.getName())
                .age(authorDTO.getAge())
                .build();

        return mapToDTO(authorRepository.save(author));
    }

    // get all the Authors [GET]
    public List<AuthorDTO> getAuthors()
    {
        return authorRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // get a specific author by his id;
    public AuthorDTO getAuthorById(Long id)
    {
        AuthorEntity author = authorRepository.findById(id)
                .orElseThrow(() -> new AuthorNotFoundException("Author not found with this id:"+id));

        return mapToDTO(author);
    }

    // update an author [PUT]
    public AuthorDTO updateAuthor(Long id, AuthorDTO authorDTO)
    {
        AuthorEntity author = authorRepository.findById(id)
                .orElseThrow(()-> new AuthorNotFoundException("Author not found with this id:"+id));

        author.setName(authorDTO.getName());
        author.setAge(authorDTO.getAge());

        return mapToDTO(authorRepository.save(author));
    }

    // delete an author [DELETE]
    public Boolean deleteAuthor(Long id)
    {
        boolean isAuthorExist = authorRepository.existsById(id);
        if(!isAuthorExist)
            throw new AuthorNotFoundException("Author not found with this id:"+id);
        authorRepository.deleteById(id);
        return true;
    }

    //search by name
    public List<AuthorDTO> findAuthorsByName(String name)
    {
        List<AuthorEntity> authors = authorRepository.findByNameContainingIgnoreCase(name);
        if(authors.isEmpty())
            throw new AuthorNotFoundException("Author not found with this name:"+name);

        return authors.stream()
                .map(this::mapToDTO)
                .toList();
    }

    // mapper utility function of AuthorService.
    private AuthorDTO mapToDTO(AuthorEntity author) {
        return AuthorDTO.builder()
                .id(author.getId())
                .name(author.getName())
                .age(author.getAge())
                .build();

    }



}
