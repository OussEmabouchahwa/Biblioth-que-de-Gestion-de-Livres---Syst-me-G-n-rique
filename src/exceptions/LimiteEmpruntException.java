package exceptions;
public class LimiteEmpruntException  extends Exception {
    public   LimiteEmpruntException() {
   super("L'utilisateur a atteint la limite maximale de livres empruntés.");
     }
    
}
