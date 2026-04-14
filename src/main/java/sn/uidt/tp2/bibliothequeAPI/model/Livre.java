package sn.uidt.tp2.bibliothequeAPI.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class Livre {

    private Long id;

    @NotBlank(message = "Le titre est obligatoire.")
    private String titre;

    @NotBlank(message = "L'auteur est obligatoire.")
    private String auteur;

    @NotBlank(message = "L'ISBN est obligatoire.")
    @Pattern(regexp = "^[0-9]{13}$", message = "L'ISBN doit contenir exactement 13 chiffres.")
    private String isbn;

    @Min(value = 1450, message = "L'annee de publication doit etre comprise entre 1450 et 2026.")
    @Max(value = 2026, message = "L'annee de publication doit etre comprise entre 1450 et 2026.")
    private int anneePublication;

    private boolean disponible = true;

    public Livre() {
    }

    public Livre(Long id, String titre, String auteur, String isbn, int anneePublication, boolean disponible) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.isbn = isbn;
        this.anneePublication = anneePublication;
        this.disponible = disponible;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getAnneePublication() {
        return anneePublication;
    }

    public void setAnneePublication(int anneePublication) {
        this.anneePublication = anneePublication;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
