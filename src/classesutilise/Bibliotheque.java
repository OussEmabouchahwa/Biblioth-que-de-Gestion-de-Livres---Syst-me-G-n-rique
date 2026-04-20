package classesutilise;
import exceptions.LimiteEmpruntException;
import exceptions.LivreIndisponibleException;
import exceptions.LivreNonEmprunteException;
import java.util.*;
import inter.GestionnaireLivre;

public class Bibliotheque <T extends utilister> implements GestionnaireLivre<T> {
    private List<Livre> livres;
    private Map<Integer, T> utilisateurs;

    public Bibliotheque() {
        this.livres = new ArrayList<>();
        this.utilisateurs = new HashMap<>();
    }

    @Override
    public void ajouterLivre(Livre livre) {
        if (livre != null) {
            livres.add(livre);
        }
    }

    public void ajouterUtilisateur(T utilisateur) {
        if (utilisateur != null) {
            utilisateurs.put(utilisateur.getIdU(), utilisateur);
        }
    }

    @Override
    public void emprunterLivre(int utilisateurId, int livreId) throws Exception {
        T utilisateur = utilisateurs.get(utilisateurId);
        if (utilisateur == null) {
            throw new Exception("Utilisateur non trouvé avec l'ID: " + utilisateurId);
        }

        Livre livre = null;
        for (Livre l : livres) {
            if (l.getId() == livreId) {
                livre = l;
                break;
            }
        }

        if (livre == null) {
            throw new Exception("Livre non trouvé avec l'ID: " + livreId);
        }

        try {
            utilisateur.emprunterLivre(livre);
        } catch (LimiteEmpruntException | LivreIndisponibleException e) {
            throw e;
        }
    }

    @Override
    public void retournerLivre(int utilisateurId, int livreId) throws Exception {
        T utilisateur = utilisateurs.get(utilisateurId);
        if (utilisateur == null) {
            throw new Exception("Utilisateur non trouvé avec l'ID: " + utilisateurId);
        }

        Livre livre = null;
        for (Livre l : livres) {
            if (l.getId() == livreId) {
                livre = l;
                break;
            }
        }

        if (livre == null) {
            throw new Exception("Livre non trouvé avec l'ID: " + livreId);
        }

        try {
            utilisateur.retournerLivre(livre);
        } catch (LivreNonEmprunteException e) {
            throw e;
        }
    }

    @Override
    public void afficherLivresDisponibles() {
        System.out.println("Livres disponibles ");
        boolean hasAvailableBooks = false;
        for (Livre livre : livres) {
            if (livre.isDisponible()) {
                System.out.println("- ID: " + livre.getId() + ", Titre: " + livre.getTitre() + ", Auteur: " + livre.getAuteur());
                hasAvailableBooks = true;
            }
        }
        if (!hasAvailableBooks) {
            System.out.println("Aucun livre disponible.");
        }
    }

    // Getters for accessing the collections if needed
    public List<Livre> getLivres() {
        return livres;
    }

    public List<T> getUtilisateurs() {
        return new ArrayList<>(utilisateurs.values());
    }

    public <E> void afficherCollection(String titre, Collection<E> collection) {
        System.out.println(titre);
        if (collection.isEmpty()) {
            System.out.println("La collection est vide.");
            return;
        }
        for (E element : collection) {
            System.out.println("- " + element);
        }
    }

    public <U extends utilister> void afficherUtilisateurs(Map<Integer, U> map) {
        System.out.println("Liste des utilisateurs:");
        if (map.isEmpty()) {
            System.out.println("Aucun utilisateur trouvé.");
            return;
        }
        for (Map.Entry<Integer, U> entry : map.entrySet()) {
            System.out.println("- ID: " + entry.getKey() + ", Nom: " + entry.getValue().getNom());
        }
    }

    public void ajouterTousUtilisateurs(List<? super Etudiant> liste) {
        for (T utilisateur : utilisateurs.values()) {
            if (utilisateur instanceof Etudiant) {
                liste.add((Etudiant) utilisateur);
            }
        }
    }

    public void afficherTousLesNoms(Collection<? extends utilister> collection) {
        System.out.println("Noms des utilisateurs:");
        if (collection.isEmpty()) {
            System.out.println("Aucun utilisateur dans la collection.");
            return;
        }
        for (utilister utilisateur : collection) {
            System.out.println("- " + utilisateur.getNom());
        }
    }
}