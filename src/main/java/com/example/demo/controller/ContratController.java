package com.example.demo.controller;

import com.example.demo.model.Contrat;
import com.example.demo.service.ContratService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
@CrossOrigin("*")
public class ContratController {

    private final ContratService contratService;

    public ContratController(ContratService contratService) {
        this.contratService = contratService;
    }

    // ================= GESTIONNAIRE =================
    @PreAuthorize("hasRole('GESTIONNAIRE')")
    @PostMapping
    public Contrat create(@RequestBody Contrat contrat) {
        return contratService.createContrat(contrat);
    }

    @PreAuthorize("hasRole('GESTIONNAIRE')")
    @GetMapping
    public List<Contrat> getAll() {
        return contratService.getAllContrats();
    }

    @PreAuthorize("hasRole('GESTIONNAIRE')")
    @PutMapping("/{id}")
    public Contrat update(@PathVariable String id, @RequestBody Contrat contrat) {
        return contratService.updateContrat(id, contrat);
    }

    @PreAuthorize("hasRole('GESTIONNAIRE')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        contratService.deleteContrat(id);
    }

    // ================= CLIENT =================
    @PreAuthorize("hasRole('USER') or hasRole('GESTIONNAIRE')")
    @GetMapping("/my/{userId}")
    public List<Contrat> getMyContrats(@PathVariable String userId) {
        return contratService.getContratsByUser(userId);
    }

    // ================= PDF =================
    @PreAuthorize("hasRole('USER') or hasRole('GESTIONNAIRE')")
    @GetMapping("/pdf/{id}")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable String id) {
        Contrat contrat = contratService.getContratById(id);
        byte[] pdfBytes = contratService.generatePdf(contrat);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=contrat_" + id + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }
}