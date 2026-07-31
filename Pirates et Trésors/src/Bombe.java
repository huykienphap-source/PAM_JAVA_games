//KIEN Le Dang Huy Bombe
/**
 * @author KIEN Le Dang Huy
 * Classe représentant une bombe (ressource dynamique).
 * 
 * Une bombe inflige des dégâts aux agents destructibles qui
 * se trouvent sur sa case. Sa puissance diminue automatiquement
 * à chaque tour (tick), même sans interaction avec un agent.
 * 
 * Lorsque sa puissance atteint 0, elle disparaît du terrain.
 */
public class Bombe extends RessourceDynamique{
/**
 * Constructeur de la bombe. 
 * Initialise la bombe avec une quantité aléatoire de dégâts.
 */
    public Bombe(){
        super("Bombe",RandomManager.getInstance().randInt(10, 30));
    }

/**
 * Retourne les dégâts actuels de la bombe. 
 * @return quantité de dégâts
 */
    public int getDegats() {
        return getQuantite();
    }

/**
 * Diminue les dégâts de la bombe à chaque tour.
 */    
    public void setDegatsTick(){
        setQuantite(getQuantite()-1);
    }

/**
 * Interaction entre la bombe et un agent.
 * 
 * Si l'agent est destructible, il subit des dégâts.
 * La bombe est ensuite supprimée du terrain. 
 * @param a agent concerné
 * @param t terrain de la simulation
 */
    public void interagir(Agent a, Terrain t){
        if(a instanceof Destructible d){
            d.subirDegats(getDegats());
            System.out.println("Bombe explosée!");
            t.viderCase(getLigne(), getColonne());
        }
    }

/**
 * Mise à jour de la bombe à chaque étape de la simulation.
 * 
 * - Diminue automatiquement sa puissance
 * - Disparaît si les dégâts atteignent 0
 * @param t terrain de la simulation
 */
    public void tick(Terrain t){
        if(getLigne()==-1 || getColonne()==-1) return;
        //diminuer les dégats à chaque tick/tour
        setDegatsTick();
        if(getDegats()<=0){
            t.viderCase(getLigne(), getColonne());
        }
    }
}