//KIEN Le Dang Huy RessourceDynamique
/**
 * @author KIEN Le Dang Huy
 * Classe abstraite représentant une ressource dynamique.
 * 
 * Une ressource dynamique est une ressource dont l'état évolue
 * automatiquement au fil du temps (sans intervention d'un agent),
 * par exemple une bombe qui perd en puissance à chaque tour.
 * 
 * Cette classe étend Ressource et ajoute un comportement évolutif.
 */
public abstract class RessourceDynamique extends Ressource{
/**
 * Constructeur de la ressource dynamique.
 * @param type type de la ressource (ex: Bombe, etc.)
 * @param quantite quantité initiale de la ressource
 */
    public RessourceDynamique(String type, int quantite){
        super(type,quantite);
    }

/**
 * Méthode appelée à chaque tour de la simulation.
 * @param t terrain de la simulation
 */
    public abstract void tick(Terrain t);
}