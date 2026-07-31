//KIEN Le Dang Huy HorsTerrainException
/**
 * @author KIEN Le Dang Huy
 * Exception levée lorsqu'un agent tente de se déplacer
 * en dehors des limites du terrain.
 * 
 * Cette exception est une Exception, donc contrôlée.
 */
public class HorsTerrainException extends Exception{
/**
 * Constructeur de l'exception. 
 * @param msg message décrivant l'erreur
 */
    public HorsTerrainException(String msg){
        super(msg);
    }
}