package Projet_Java.Application.Model;

public enum FormationName {
    ID("Informatique Decisionnelle"),
    MI("MIAGE-IF"),
    MS("MIAGE-SITN");

    private String formationName;
    public String getNom() {
        return formationName;
    }

    public void setNom(String nom) {
        this.formationName = nom;
    }

    FormationName(String nom) {
        this.formationName = nom;
    }

    @Override
    public String toString() {
        return getNom();
    }

}
