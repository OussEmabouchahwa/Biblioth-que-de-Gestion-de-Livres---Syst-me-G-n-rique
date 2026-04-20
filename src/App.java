import classesutilise.Bibliotheque;
import classesutilise.Etudiant;
import classesutilise.Enseignient;
import classesutilise.Livre;
import classesutilise.utilister;
import exceptions.LimiteEmpruntException;
import exceptions.LivreIndisponibleException;
import exceptions.LivreNonEmprunteException;


public class App {
    public static void main(String[] args) {
        Bibliotheque<utilister> bib = new Bibliotheque<>();

        // Ajouter les livres
        Livre livre1 = new Livre(1, "zikolaa", " 3amro abdlhamid");
        Livre livre2 = new Livre(2, "1984", "oussema");
        Livre livre3 = new Livre(3, "lbouasa", " taher");
        Livre livre4 = new Livre(4, "banan", "fadi");
        Livre livre5 = new Livre(5, "larnab w thab", "mohamed abd sami3");

        bib.ajouterLivre(livre1);
        bib.ajouterLivre(livre2);
        bib.ajouterLivre(livre3);
        bib.ajouterLivre(livre4);
        bib.ajouterLivre(livre5);

        // Créer les utilisateurs
        Etudiant etudiant1 = new Etudiant(1, "malak");
        Enseignient enseignant1 = new Enseignient(2, "taher");

        bib.ajouterUtilisateur(etudiant1);
        bib.ajouterUtilisateur(enseignant1);

        System.out.println("l senario lawl");
        try {
            bib.emprunterLivre(etudiant1.getIdU(), 1);
            System.out.println("Emprunt ok pour malak.");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        bib.afficherLivresDisponibles();

        System.out.println("\n senario 2 : kteb deja mojod");
        try {
            bib.emprunterLivre(enseignant1.getIdU(), 1);
            System.out.println("emprunt ok pour taher.");
        } catch (LivreIndisponibleException e) {
            System.out.println("Exception attendue : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur inattendue : " + e.getMessage());
        }
        bib.afficherLivresDisponibles();

        System.out.println("\n=== Scénario 3 : dépasser la limite d'emprunts ===");
        try {
            bib.emprunterLivre(etudiant1.getIdU(), 2);
            bib.emprunterLivre(etudiant1.getIdU(), 3);
            bib.emprunterLivre(etudiant1.getIdU(), 4);
            bib.emprunterLivre(etudiant1.getIdU(), 5);
            System.out.println("L'étudiant Alice a emprunté trop de livres sans exception.");
        } catch (LimiteEmpruntException e) {
            System.out.println("Exception attendue : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur inattendue : " + e.getMessage());
        }
        bib.afficherLivresDisponibles();

        System.out.println("\n=== Scénario 4 : retour d'un livre non emprunté ===");
        try {
            bib.retournerLivre(enseignant1.getIdU(), 2);
            System.out.println("Retour réussi pour l'enseignant taher.");
        } catch (LivreNonEmprunteException e) {
            System.out.println("Exception attendue : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur inattendue : " + e.getMessage());
        }
        bib.afficherLivresDisponibles();

        System.out.println("runts finaux par utilisateur");
        for (utilister utilisateur : bib.getUtilisateurs()) {
            utilisateur.afficherEmprunts();
            System.out.println();
        }
    }
}
