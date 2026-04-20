package classesutilise;
import exceptions.LimiteEmpruntException;
import exceptions.LivreIndisponibleException;
import exceptions.LivreNonEmprunteException;

public abstract class utilister   {
    public int idU;
    public String nom;
    public Livre[] livresEmpruntes;
    
    public int getIdU() {
        return idU;
    }
    
    public void setIdU(int idU) {
        this.idU = idU;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public Livre[] getLivresEmpruntes() {
        return livresEmpruntes;
    }
    
    public void setLivresEmpruntes(Livre[] livresEmpruntes) {
        this.livresEmpruntes = livresEmpruntes;
    }
    
    public utilister(int idU, String nom ) {
        this.idU = idU;
        this.nom = nom;
        this.livresEmpruntes = new Livre[10];
    }
    
    protected abstract int getMaxEmprunts();
    
    public void emprunterLivre(Livre livre) throws LimiteEmpruntException, LivreIndisponibleException {
        // ne7seb 3adad lktb li 3ndna
        int countEmprunts = 0;
        for (Livre l : livresEmpruntes) {
            if (l != null) countEmprunts++;
        }
        
        // intabto m limite
        if (countEmprunts >= getMaxEmprunts()) {
            throw new LimiteEmpruntException();
        }
        
        // nthabt etha kn  lktb mawjod
        if (!livre.isDisponible()) {
            throw new LivreIndisponibleException();
        }
        
        // nloj 3la blasa w n7ot lktab w n3ayt l method ta3 mark indisponible
        for (int i = 0; i < livresEmpruntes.length; i++) {
            if (livresEmpruntes[i] == null) {
                livresEmpruntes[i] = livre;
                livre.MarquerIndisponible();
                break;
            }
        }
    }
    
    public void retournerLivre(Livre livre) throws LivreNonEmprunteException {
        boolean found = false;
        for (int i = 0; i < livresEmpruntes.length; i++) {
            if (livresEmpruntes[i] != null && livresEmpruntes[i].equals(livre)) {
                livresEmpruntes[i] = null;
                livre.MarquerDisponible();
                found = true;
                break;
            }
        }
        
        if (!found) {
            throw new LivreNonEmprunteException();
        }
    }
    
    public void afficherEmprunts() {
        System.out.println("Livres empruntés par " + nom + " (ID: " + idU + "):");
        boolean hasBooks = false;
        for (Livre livre : livresEmpruntes) {
            if (livre != null) {
                System.out.println("- " + livre.getTitre() + " par " + livre.getAuteur());
                hasBooks = true;
            }
        }
        if (!hasBooks) {
            System.out.println("Aucun livre emprunté.");
        }
    }
}
