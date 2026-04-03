package com.example.demo.service;

import com.example.demo.model.Contrat;
import com.example.demo.repository.ContratRepository;
import org.springframework.stereotype.Service;

import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ContratService {

    private final ContratRepository contratRepository;

    public ContratService(ContratRepository contratRepository) {
        this.contratRepository = contratRepository;
    }

    // 🔹 Gestionnaire - création de contrat
    public Contrat createContrat(Contrat contrat) {
        if (contrat.getCreatedAt() == null) {
            contrat.setCreatedAt(new java.util.Date());
        }
        return contratRepository.save(contrat);
    }

    // 🔹 Récupérer tous les contrats (gestionnaire)
    public List<Contrat> getAllContrats() {
        return contratRepository.findAll();
    }

    // 🔹 Mettre à jour un contrat
    public Contrat updateContrat(String id, Contrat c) {
        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));
        contrat.setNumero(c.getNumero());
        contrat.setType(c.getType());
        contrat.setDateDebut(c.getDateDebut());
        contrat.setDateFin(c.getDateFin());
        contrat.setStatut(c.getStatut());
        return contratRepository.save(contrat);
    }

    // 🔹 Supprimer un contrat
    public void deleteContrat(String id) {
        contratRepository.deleteById(id);
    }

    // 🔹 Récupérer les contrats d’un utilisateur (client)
    public List<Contrat> getContratsByUser(String userId) {
        return contratRepository.findByUserId(userId);
    }

    // 🔹 Récupérer un contrat par ID
    public Contrat getContratById(String id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));
    }

    // 🔹 Générer un PDF d’un contrat
    public byte[] generatePdf(Contrat contrat) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PdfWriter writer = new PdfWriter(baos);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc);

            document.add(new Paragraph("Contrat ID: " + contrat.getId()));
            document.add(new Paragraph("Numéro: " + contrat.getNumero()));
            document.add(new Paragraph("Type: " + contrat.getType()));
            document.add(new Paragraph("Client: " + contrat.getUserId()));
            document.add(new Paragraph("Statut: " + contrat.getStatut()));
            document.add(new Paragraph("Date début: " + contrat.getDateDebut()));
            document.add(new Paragraph("Date fin: " + contrat.getDateFin()));

            document.close();
            return baos.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la génération du PDF", e);
        }
    }
}