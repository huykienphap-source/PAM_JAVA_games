//KIEN Le Dang Huy Simulation
import java.util.ArrayList;
/**
 * @author KIEN Le Dang Huy
 * Classe principale de simulation.
 * 
 * Cette classe gère :
 * - le terrain de jeu
 * - la liste des agents (Marine, Pirate, etc.)
 * - la liste des ressources (Bombe, Trésor)
 * 
 * Elle orchestre le déroulement de la simulation :
 * initialisation, exécution des étapes et affichage des états.
 */
public class Simulation{
    private Terrain terrain;
    private ArrayList<Agent> agents;
    private ArrayList<Ressource> ressources;

/**
 * Constructeur de la simulation.
 * Initialise le terrain, les agents et les ressources.
 * @param nbLig nombre de lignes du terrain
 * @param nbCol nombre de colonnes du terrain
 * @param nbAgents nombre d'agents à créer
 * @param nbRessources nombre de ressources à placer
 */
    public Simulation(int nbLig, int nbCol, int nbAgents, int nbRessources){
        terrain=new Terrain(nbLig,nbCol);
        agents=new ArrayList<Agent>();
        ressources=new ArrayList<Ressource>();

        initRessources(nbRessources);
        initAgents(nbAgents);
    }

/**
 * Initialise aléatoirement les ressources sur le terrain.
 * 
 * Chaque ressource est placée à une position valide
 * et stockée dans la liste globale des ressources.
 * 
 * @param m nombre de ressources à créer
 */
    //seulement Simulation peut utiliser cela
    private void initRessources(int m){
        // Terrain initial : il est vide
		terrain.afficher(2);
        // Informations sur le terrain
		System.out.println(terrain);
        RandomManager rm=RandomManager.getInstance();
        for(int i=0;i<m;i++){
            //random la position
            int lig = rm.randInt(1, terrain.nbLignes);
            int col = rm.randInt(1, terrain.nbColonnes);

            //random type de ressources
            Ressource r;
            if(rm.randInt(1, 100)<=60){ //60%
                r=new Tresor();
            }else{
                r=new Bombe();
            }
            System.out.println("\nCréation d'une ressource="+r);

            //placer sur le terrain
            if(terrain.setCase(lig, col, r)){
                System.out.println("Ajout de " +r+" effectuée !");
                //si terrain.setCase(lig, col, r) OK par compilateur
                //donc c'est déjà validé la position
                //donc on ne doit pas faire les exceptions pour r.setPosition(lig, col)
                r.setPosition(lig, col);
                ressources.add(r);
            } else{
                System.out.println("Ajout de " +r+" impossible, la case est occupée !");
            }
        }

        terrain.afficher(6);
        // Informations sur le terrain
		System.out.println(terrain);

    }

/**
 * Initialise aléatoirement les agents sur le terrain.
 * 
 * Les agents sont soit des Marines soit des Pirates
 * selon une distribution probabiliste.
 * 
 * @param n nombre d'agents à créer
 */
    //seulement Simulation peut utiliser cela
    private void initAgents(int n){
        RandomManager rm=RandomManager.getInstance();
        for(int i=0;i<n;i++){
            //random la position
            int lig = rm.randInt(1, terrain.nbLignes);
            int col = rm.randInt(1, terrain.nbColonnes);

            //random type d'agents
            Agent a;
            int x=rm.randInt(1,100);
            if(x<=40){ //40%
                a=new Marine(lig, col, terrain, this);
            }else{ //60%
                a=new Pirate(lig, col, terrain, this);
            }
            agents.add(a);
            System.out.println("Ajout de " +a+" effectuée !");
        }
    }

/**
 * Retourne la liste des agents présents dans la simulation.
 * @return liste des agents
 */
    public ArrayList<Agent> getAgents(){
        return agents;
    }

/**
 * Affiche l'état actuel de la simulation :
 * - tous les agents
 * - toutes les ressources
 */
    //seulement Simulation peut utiliser cela
    private void afficherEtat(){
        System.out.println("---- AGENTS ----");
        //état des agents
        for(Agent a : agents){
            System.out.println(a);
        }
        System.out.println("---- RESSOURCES ----");
        //état des ressources
        for(Ressource r : ressources){
            System.out.println(r);
        }
    }

/**
 * Exécute une étape de simulation.
 * 
 * Étapes :
 * 1. Chaque agent agit
 * 2. Mise à jour des ressources dynamiques
 * 3. Suppression des ressources détruites
 * 4. Affichage de l'état
 */
    public void etape(){
        System.out.println("===== NOUVELLE SIMULATION =====");
        //action des agents
        for(Agent a:agents){
            a.agir();
        }

        for(Agent a : agents){
            //mettre les pirates arrêtées de même coordonnées que le marine
            if(a instanceof Pirate p && p.getCapture() && p.getPorteur() != null){
                p.setLigneColonne(p.getPorteur().getLigne(),p.getPorteur().getColonne());
            }
        }

        //changement de ressources
        for(int i=0; i < ressources.size(); i++){
            Ressource r=ressources.get(i);
            if(r instanceof Bombe b){
                b.tick(terrain);
            }

            //si déjà viderCase(...) donc on supprime le ressource
            if(r.getLigne()==-1 || r.getColonne()==-1){
                ressources.remove(i);
                i--;
            }
    }

        //affichage de l'état et du terrain
        afficherEtat();
        terrain.afficher(6);
    }

/**
 * Lance la simulation sur un nombre donné d'étapes.
 * @param nbEtapes nombre total d'étapes à exécuter
 */
    public void simulation(int nbEtapes){
        for(int i=0; i<nbEtapes; i++){
            etape();
        }
        System.out.println("===== FIN SIMULATION =====");
        System.out.println("Liste des ressources présentes actuellement sur le terrain :");
		ArrayList<Ressource> liste = terrain.lesRessources();
		for (Ressource r : liste) {
			System.out.println("- "+r);
		}
    }
}