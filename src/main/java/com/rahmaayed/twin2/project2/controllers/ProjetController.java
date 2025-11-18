package com.rahmaayed.twin2.project2.controllers;


import com.rahmaayed.twin2.project2.DTO.ProjetDTO;
import com.rahmaayed.twin2.project2.services.ProjetService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Gestion DTO Auto")
@RestController
@RequestMapping("/api/projets")
@AllArgsConstructor
public class ProjetController {

    private final ProjetService projetService;

    @GetMapping("/{id}")
    public ProjetDTO getProjetById(@PathVariable long id) {
        return projetService.getProjet(id);
    }
}
