package com.cine.cinemanager.repository;
import com.cine.cinemanager.entity.MoviesEntity;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MoviesRepository extends JpaRepository<MoviesEntity, Long> {
    List<MoviesEntity> findByTitleContainingIgnoreCase(String title);
}
