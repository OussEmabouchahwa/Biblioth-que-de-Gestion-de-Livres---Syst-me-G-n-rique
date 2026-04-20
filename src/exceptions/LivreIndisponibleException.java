package exceptions;
public class LivreIndisponibleException  extends Exception {
    public  LivreIndisponibleException() {
        super("Le livre demandé n'est pas disponible.");
    }
    
}
