package com.proje.ytmProje.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.proje.ytmProje.dto.ProfilOzetiResponseDTO;
import com.proje.ytmProje.pattern.ProfilFacade;

@RestController
@RequestMapping("/api/profil")
@RequiredArgsConstructor
public class ProfilController {

    private final ProfilFacade profilFacade;

    @GetMapping("/{id}")
    public ResponseEntity<ProfilOzetiResponseDTO> getProfil(@PathVariable Long id) {
        return ResponseEntity.ok(profilFacade.tamProfilGetir(id));
    }
}
