package exceptions;
public class LivreNonEmprunteException  extends Exception {
    public  LivreNonEmprunteException() {
        super("Ce livre n'a pas été emprunté par l'utilisateur.");
    }
    
}
