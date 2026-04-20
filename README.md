# Bibliothèque de Gestion de Livres - Système Générique

Un système de gestion de bibliothèque Java utilisant la programmation générique pour gérer les emprunts de livres par différents types d'utilisateurs (étudiants et enseignants).

## 📋 Description du Projet

Ce projet implémente un système de bibliothèque complet avec :
- Gestion générique des utilisateurs (étudiants et enseignants)
- Gestion des emprunts et retours de livres
- Contrôle des limites d'emprunt selon le type d'utilisateur
- Gestion des exceptions pour les cas d'erreur
- Interface générique pour l'extensibilité

## 🏗️ Structure du Projet

```
src/
├── App.java                          # Point d'entrée principal
├── BibliothequeTest.java             # Classe de test des fonctionnalités
├── classesutilise/                   # Package principal des classes métier
│   ├── Bibliotheque.java            # Classe générique de gestion de bibliothèque
│   ├── utilister.java               # Classe abstraite des utilisateurs
│   ├── Etudiant.java                # Implémentation pour les étudiants
│   ├── Enseignient.java             # Implémentation pour les enseignants
│   └── Livre.java                   # Classe représentant un livre
├── exceptions/                       # Package des exceptions personnalisées
│   ├── LimiteEmpruntException.java  # Exception pour dépassement de limite
│   ├── LivreIndisponibleException.java # Exception pour livre indisponible
│   └── LivreNonEmprunteException.java  # Exception pour retour non autorisé
└── inter/                           # Package des interfaces
    └── GestionnaireLivre.java       # Interface générique pour gestionnaire
```

## 🎯 Fonctionnalités

### Gestion des Utilisateurs
- **Classe abstraite `utilister`** : Base pour tous les types d'utilisateurs
- **Étudiants** : Limite d'emprunt de 3 livres
- **Enseignants** : Limite d'emprunt de 10 livres
- Méthodes communes : emprunter, retourner, afficher emprunts

### Gestion des Livres
- **Classe `Livre`** : Représentation complète d'un livre avec ID, titre, auteur, disponibilité
- Méthodes de marquage disponible/indisponible
- Recherche par ID

### Bibliothèque Générique
- **Classe `Bibliotheque<T extends utilister>`** : Gestionnaire générique
- Support pour tous types d'utilisateurs étendant `utilister`
- Collections : `List<Livre>` et `Map<Integer, T>`
- Méthodes génériques avancées

### Gestion des Exceptions
- `LimiteEmpruntException` : Dépassement de limite d'emprunt
- `LivreIndisponibleException` : Tentative d'emprunt d'un livre indisponible
- `LivreNonEmprunteException` : Tentative de retour d'un livre non emprunté

## 🔧 Méthodes Principales

### Classe utilister (Utilisateur)
```java
protected abstract int getMaxEmprunts();           // Définit la limite d'emprunt
void emprunterLivre(Livre livre);                  // Emprunte un livre
void retournerLivre(Livre livre);                  // Retourne un livre
void afficherEmprunts();                           // Affiche les emprunts
```

### Classe Bibliotheque<T>
```java
void ajouterLivre(Livre livre);                    // Ajoute un livre
void ajouterUtilisateur(T utilisateur);            // Ajoute un utilisateur
void emprunterLivre(int utilisateurId, int livreId); // Emprunte pour un utilisateur
void retournerLivre(int utilisateurId, int livreId); // Retourne pour un utilisateur
void afficherLivresDisponibles();                  // Affiche les livres disponibles
```

### Méthodes Génériques
```java
<T> void afficherCollection(String titre, Collection<T> collection);
<U extends utilister> void afficherUtilisateurs(Map<Integer, U> map);
void ajouterTousUtilisateurs(List<? super Etudiant> liste);
void afficherTousLesNoms(Collection<? extends utilister> collection);
```

## 🚀 Comment Exécuter

### Prérequis
- Java JDK 8 ou supérieur
- VS Code avec extension Java

### Compilation
```bash
cd c:\dev\generique
javac -d bin/classes -cp src src/classesutilise/*.java src/inter/*.java src/exceptions/*.java src/*.java
```

### Exécution
```bash
# Exécution de l'application principale
java -cp bin App

# Exécution des tests
java -cp bin BibliothequeTest
```

## 🧪 Scénarios de Test

La classe `BibliothequeTest` teste les scénarios suivants :

1. **Emprunt réussi** : Utilisateur emprunte un livre disponible
2. **Livre indisponible** : Tentative d'emprunt d'un livre déjà emprunté → `LivreIndisponibleException`
3. **Limite dépassée** : Tentative de dépassement de limite d'emprunt → `LimiteEmpruntException`
4. **Retour non autorisé** : Tentative de retour d'un livre non emprunté → `LivreNonEmprunteException`

### Exemple de Test
```java
Bibliotheque<utilister> bibliotheque = new Bibliotheque<>();

// Ajout de livres
Livre livre1 = new Livre(1, "Le Petit Prince", "Antoine de Saint-Exupéry");
bibliotheque.ajouterLivre(livre1);

// Ajout d'utilisateurs
Etudiant etudiant = new Etudiant(1, "Alice");
bibliotheque.ajouterUtilisateur(etudiant);

// Emprunt
bibliotheque.emprunterLivre(1, 1); // Alice emprunte "Le Petit Prince"
```

## 🎨 Concepts Avancés Utilisés

### Programmation Générique
- **Types paramétrés** : `Bibliotheque<T extends utilister>`
- **Wildcards** : `? extends utilister`, `? super Etudiant`
- **Méthodes génériques** : `<T> void afficherCollection(...)`

### Héritage et Polymorphisme
- **Classe abstraite** : `utilister` avec méthode abstraite `getMaxEmprunts()`
- **Implémentations concrètes** : `Etudiant` et `Enseignient`
- **Interface générique** : `GestionnaireLivre<T>`

### Gestion d'Exceptions
- **Exceptions personnalisées** étendant `Exception`
- **Propagation d'exceptions** dans la chaîne d'appel
- **Gestion centralisée** dans la classe `Bibliotheque`

### Collections Java
- **List** pour les livres (accès séquentiel)
- **Map** pour les utilisateurs (accès par clé)
- **ArrayList** et **HashMap** comme implémentations

## 📈 Extensibilité

Le système est conçu pour être facilement extensible :
- Ajout de nouveaux types d'utilisateurs (ex: `ProfesseurVisiteur`)
- Nouvelles fonctionnalités dans `Bibliotheque`
- Types de collections personnalisés
- Nouvelles exceptions métier

## 🤝 Contribution

Pour contribuer :
1. Respecter la structure des packages
2. Maintenir la généricité du code
3. Ajouter des tests pour les nouvelles fonctionnalités
4. Documenter les nouvelles méthodes

---

**Note** : Ce projet démontre l'utilisation avancée des concepts de programmation orientée objet en Java, particulièrement la généricité et la gestion d'exceptions.
