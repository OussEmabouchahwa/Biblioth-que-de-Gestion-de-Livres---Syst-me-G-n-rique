package classesutilise;

public class Etudiant extends utilister {
        @Override
        protected int getMaxEmprunts() {
            return 3; 
        }
        public Etudiant(int idU, String nom ) {
            super(idU, nom);
        }
    
}
