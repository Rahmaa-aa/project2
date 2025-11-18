package com.rahmaayed.twin2.project2.mappers;

import com.rahmaayed.twin2.project2.DTO.ProjetDTO;
import com.rahmaayed.twin2.project2.entities.Projet;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjetMapper {

    @Mapping(target = "libelleProjet", source = "nom") // Renommage
    ProjetDTO toDto(Projet projet);
    // MapStruct génère automatiquement l'implementation !
}