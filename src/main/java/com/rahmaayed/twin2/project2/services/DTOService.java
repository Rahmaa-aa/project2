package com.rahmaayed.twin2.project2.services;

import com.rahmaayed.twin2.project2.DTO.ProjetDetailDTO;
import com.rahmaayed.twin2.project2.entities.ProjetDetail;
import com.rahmaayed.twin2.project2.repositories.ProjetDetailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
public class DTOService {

    @Autowired
    private ProjetDetailRepository projetDetailRepository; // ✅ injection automatique

    public ProjetDetailDTO getDetailsProjet(Long id) {
        ProjetDetail detail = projetDetailRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Détails du projet non trouvés"));

        return convertToDto(detail);
    }

    private ProjetDetailDTO convertToDto(ProjetDetail detail) {
        ProjetDetailDTO dto = new ProjetDetailDTO();
        dto.setDescription(detail.getDescription());
        dto.setTechnologie(detail.getTechnologie());

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        dto.setDateDebut(detail.getDateDebut().format(formatter));

        return dto;
    }
}
