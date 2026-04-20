package classesutilise;
import exceptions.LimiteEmpruntException;
import exceptions.LivreIndisponibleException;
public class Enseignient extends utilister {
        public int dureeEmpreunte ; 
        public int getDureeEmpreinte() {
            return dureeEmpreunte;
        }
        public void setDureeEmpreinte(int dureeEmpreinte) {
            this.dureeEmpreunte = dureeEmpreinte;
        }
        @Override
        protected int getMaxEmprunts() {
            return 10; 
        }
        public Enseignient(int idU, String nom ) {
            super(idU, nom);
        }
        @Override
        public void emprunterLivre(Livre livre) throws LimiteEmpruntException, LivreIndisponibleException {
            super.emprunterLivre(livre);
            
        }
    
}
