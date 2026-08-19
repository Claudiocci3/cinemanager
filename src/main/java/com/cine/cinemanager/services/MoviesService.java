package com.cine.cinemanager.services;

import com.cine.cinemanager.dto.MoviesRespondeDto;
import com.cine.cinemanager.entity.MoviesEntity;
import com.cine.cinemanager.repository.MoviesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MoviesService {
    
    private final MoviesRepository moviesRepository;

    private static MoviesRespondeDto convertToDto(MoviesEntity movie) {
        MoviesRespondeDto dto = new MoviesRespondeDto();
        dto.setTitle(movie.getTitle());
        dto.setGenre(movie.getGenre());
        dto.setDurationMinutes(movie.getDurationMinutes());
        return dto;
    }

    public List<MoviesRespondeDto> getAllMovies() {
        return moviesRepository.findAll()
                .stream()
                .map(MoviesService::convertToDto)
                .toList();
    }

    public List<MoviesRespondeDto> searchByTitle(String title) {
        return moviesRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(MoviesService::convertToDto)
                .toList();
    }
}