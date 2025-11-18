package com.rahmaayed.twin2.project2.repositories;

import com.rahmaayed.twin2.project2.entities.Equipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipeRepository extends JpaRepository<Equipe, Long> {


}