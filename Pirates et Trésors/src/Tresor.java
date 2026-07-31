//KIEN Le Dang Huy Tresor
/**
 * @author KIEN Le Dang Huy
 * Classe représentant une ressource de type Trésor.
 * 
 * Un trésor contient une quantité d'or aléatoire.
 * Il peut être collecté par un agent implémentant
 * l'interface Collecteur.
 */
public class Tresor extends Ressource{
/**
 * Constructeur du trésor.
 * Initialise une quantité d'or aléatoire entre 5 et 15.
 */
    public Tresor(){
        super("Tresor",RandomManager.getInstance().randInt(5, 15));
    }

/**
 * Retourne la quantité d'or contenue dans le trésor. 
 * @return quantité d'or
 */
    public int getOr() {
        return getQuantite();
    }

/**
 * Interaction entre le trésor et un agent.
 * 
 * Si l'agent est un Collecteur, il récupère l'or
 * et le trésor est supprimé du terrain.
 * @param a agent en interaction
 * @param t terrain de simulation
 */
    public void interagir(Agent a, Terrain t){
        if(a instanceof Collecteur c){
            c.collecterTresor(getOr());
            System.out.println("Trésor trouvé!");
            t.viderCase(getLigne(), getColonne());
        }
    }
}