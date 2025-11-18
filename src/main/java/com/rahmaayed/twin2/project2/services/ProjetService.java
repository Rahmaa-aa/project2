package com.rahmaayed.twin2.project2.services;

import com.rahmaayed.twin2.project2.DTO.ProjetDTO;
import com.rahmaayed.twin2.project2.entities.Projet;
import com.rahmaayed.twin2.project2.mappers.ProjetMapper;
import com.rahmaayed.twin2.project2.repositories.ProjetRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ProjetService {

    private final ProjetRepository projetRepository;
    private final ProjetMapper mapper;

    public ProjetDTO getProjet(long id) {
        Projet projet = projetRepository.findById(id).orElseThrow(() -> new RuntimeException("Projet non trouvé"));
        return mapper.toDto(projet); // Conversion en 1 ligne
    }

}
