package classesutilise;

public class Livre  {
    public int id ;
    public String titre;
    public String auteur;
    public boolean disponible;
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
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
    public boolean isDisponible() {
        return disponible;
    }
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    public Livre(int id, String titre, String auteur) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
        this.disponible = true; 
    }
    public void MarquerIndisponible() {
        this.disponible = false;
    }
    public void MarquerDisponible() {
        this.disponible = true;
    }
}
