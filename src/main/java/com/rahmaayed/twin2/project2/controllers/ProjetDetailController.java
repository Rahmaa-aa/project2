package com.rahmaayed.twin2.project2.controllers;
import com.rahmaayed.twin2.project2.DTO.ProjetDetailDTO;
import com.rahmaayed.twin2.project2.services.DTOService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Gestion DTO Manuelle")
@RestController
@RequestMapping("/DTO")
@RequiredArgsConstructor
public class ProjetDetailController {

    private final DTOService dtoService;

    @GetMapping("/{id}/details")
    public ProjetDetailDTO getDetails(@PathVariable Long id) {
        return dtoService.getDetailsProjet(id);
    }
}
