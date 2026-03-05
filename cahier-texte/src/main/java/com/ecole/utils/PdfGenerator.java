package com.ecole.utils;

import com.ecole.models.Seance; // Import de ton modèle
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;
import java.util.List; // Import de java.util.List

public class PdfGenerator {
    // Vérifie bien le nom : genererFiche
    public static void genererFiche(List<Seance> seances, String path) {
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, new FileOutputStream(path));
            document.open();

            Font f = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Paragraph p = new Paragraph("FICHE DE SUIVI PEDAGOGIQUE", f);
            p.setAlignment(Element.ALIGN_CENTER);
            document.add(p);
            document.add(new Paragraph(" ")); 

            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);
            table.addCell("Date");
            table.addCell("Cours");
            table.addCell("Duree");
            table.addCell("Contenu");

            for (Seance s : seances) {
                table.addCell(s.getDate().toString());
                table.addCell(s.getNomCours());
                table.addCell(s.getDuree() + " min");
                table.addCell(s.getContenu());
            }

            document.add(table);
            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}