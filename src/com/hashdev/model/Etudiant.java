package com.hashdev.model;

import java.util.Objects;

public class Etudiant {
    private final String matricule;
    private String nom;
    private double note;

    public Etudiant(String matricule, String nom, double note) {
        if (matricule == null || matricule.isBlank()) throw new IllegalArgumentException("matricule null or blank");
        this.matricule = matricule;
        this.setNom(nom);
        this.note = note;
    }
    public String getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if (nom == null || nom.isBlank()) throw new IllegalArgumentException("nom null or blank");
        this.nom = nom;
    }



    public double getNote() {
        if (note < 0 || note > 20) throw new IllegalArgumentException("note should be between 0-20 ");

        return note;
    }

    public void setNote(double note) {
        this.note = note;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Etudiant etudiant = (Etudiant) o;
        return Objects.equals(matricule, etudiant.matricule);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(matricule);
    }

    @Override
    public String toString() {
        return
                "matricule :'" + matricule + '\'' +
                ", nom :'" + nom + '\'' +
                ", note :" + note
                ;
    }
}
