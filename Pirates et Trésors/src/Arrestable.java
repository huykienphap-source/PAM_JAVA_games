//KIEN Le Dang Huy Arrestable
/**
 * @author KIEN Le Dang Huy
 * Interface représentant un agent pouvant être arrêté.
 */
public interface Arrestable{
/**
 * Méthode appelée lorsqu'un agent est arrêté.
 * Généralement, cela entraîne la perte de ses ressources
 * et/ou la mise à zéro de ses points de vie.
 */
    public void etreArrete();

/**
 * Indique si l'agent est encore vivant. 
 * @return true si l'agent est vivant, false sinon
 */
    public boolean estVivante();
}