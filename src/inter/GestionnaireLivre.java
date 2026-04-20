package inter;

import classesutilise.Livre;
import classesutilise.utilister;

public interface GestionnaireLivre <T extends utilister> {

    public void ajouterLivre(Livre livre) throws Exception;
    public void emprunterLivre(int utilisateurId, int livreid) throws Exception;
    public void retournerLivre(int utilisateurId, int livreid) throws Exception;
    public void afficherLivresDisponibles();
    
}
