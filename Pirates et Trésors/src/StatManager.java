//KIEN Le Dang Huy StatManager
/**
 * @author KIEN Le Dang Huy
 * Classe Singleton permettant de gérer les statistiques
 * globales de la simulation.
 * 
 * Elle centralise toutes les informations importantes :
 * - nombre d'agents créés
 * - nombre de pirates arrêtés
 * - quantité d'or collecté
 * - nombre d'événements (bombes, pannes, etc.)
 */
public class StatManager{
    //Singleton (classe d'un seul objet crée)
    private static StatManager instance;
    private int totalOr; //nombre d'or que les pirates trouvent
    private int pirateArrete; //nombre de pirates arrêtés par les marines
    private int bombeActivee; //nombre de bombes activées (pirates et aussi marines)
    private int nbMarine; //nombre de marines crées
    private int nbPirate; //nombre de pirates crées
    private int nbEnPanne; //nombre de fois que le marine est en panne

/**
 * Constructeur privé pour garantir le pattern Singleton.
 */
    private StatManager(){
        totalOr=0;
        pirateArrete=0;
        bombeActivee=0;
        nbMarine=0;
        nbPirate=0;
        nbEnPanne=0;
    }

/**
 * Retourne l'unique instance de StatManager.
 * @return instance unique
 */
    public static StatManager getInstance(){
        if(instance==null){
            instance=new StatManager();
        }
        return instance;
    }

/**
 * Ajoute une quantité d'or collectée.
 * @param nombre quantité d'or
 */
    public void addOr(int nombre) {
        totalOr+=nombre;
    }

/**
 * Incrémente le nombre de pirates arrêtés.
 */
    public void addPirateArrete() {
        pirateArrete++;
    }

/**
 * Incrémente le nombre d'activations de bombes.
 */
    public void addBombeActivee() {
        bombeActivee++;
    }

/**
 * Incrémente le nombre de marines créés.
 */
    public void addNbMarine(){
        nbMarine++;
    }

/**
 * Incrémente le nombre de pirates créés.
 */
    public void addNbPirate(){
        nbPirate++;
    }

/**
 * Incrémente le nombre de mises en panne des marines.
 */
    public void addNbEnPanne(){
        nbEnPanne++;
    }

/**
 * Affiche toutes les statistiques de la simulation.
 */
    public void affichage() {
        System.out.println("- Nombre de marines: "+nbMarine);
        System.out.println("- Nombre de pirates: "+nbPirate);
        System.out.println("- Or: "+totalOr);
        System.out.println("- Pirates arrêtées: "+pirateArrete);
        System.out.println("- Bombes activées: "+bombeActivee);
        System.out.println("- Nombre de fois (en panne): "+nbEnPanne);
    }
}