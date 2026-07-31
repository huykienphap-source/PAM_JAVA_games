
import javax.management.RuntimeErrorException;

//KIEN Le Dang Huy Agent
/**
 * @author KIEN Le Dang Huy
 * Classe abstraite représentant un Agent.
 * Un agent possède une position sur le terrain (ligne, colonne),
 * un niveau de santé (health), ainsi qu'une référence vers le terrain
 * et la simulation auxquels il appartient.
 * 
 * Les sous-classes doivent implémenter la méthode agir() pour définir
 * le comportement de l'agent à chaque étape de la simulation.
 */
public abstract class Agent {
    protected int lig; //à partir de 1
    protected int col; //à partir de 1
    protected int health;
    protected Terrain terrain;
    protected Simulation simulation;

/**
 * Constructeur du Agent.
 * @param lig ligne initiale
 * @param col colonne initiale
 * @param terrain terrain de la simulation
 * @param simulation simulation associée
 */
    public Agent(int lig, int col, int health, Terrain terrain, Simulation simulation){
        if(lig>0 && lig<=20){
            if(col>0 && col<=20){
                this.lig=lig;
                this.col=col;
                this.health=health;
                this.terrain=terrain;
                this.simulation=simulation;
            }else{
                throw new RuntimeException("Agent:constructeur nbColonnes="+col+" hors bornes (0<nbColonnes<="+20+")");
            }
        }else{
            throw new RuntimeException("Agent:constructeur nbLignes="+lig+" hors bornes (0<nbLignes<="+20+")");
        }
    }

/**
 * Méthode abstraite représentant l'action de l'agent à chaque tour.
 * Doit être implémentée par les sous-classes.
 */
    public abstract void agir(); 

/**
 * Retourne la ligne actuelle de l'agent.
 * @return la ligne
 */
    public int getLigne(){
        return lig;
    }

/**
 * Retourne la colonne actuelle de l'agent.
 * @return la colonne
 */
    public int getColonne(){
        return col;
    }

/**
 * Calcule la distance euclidienne entre l'agent et une position donnée.
 * @param lig ligne cible
 * @param col colonne cible
 * @return distance entre l'agent et la position (lig, col)
 */
    public double distance(int lig, int col){
        return Math.sqrt((this.lig-lig)*(this.lig-lig)+(this.col-col)*(this.col-col));
    }

/**
 * Déplace l'agent vers une nouvelle position si elle est valide. 
 * @param lig nouvelle ligne
 * @param col nouvelle colonne
 * @throws HorsTerrainException si la position est hors du terrain
 */
    public void seDeplacer(int lig, int col) throws HorsTerrainException{
        if(!terrain.sontValides(lig, col)){
            throw new HorsTerrainException("Déplacement hors terrain");
        }
        this.lig=lig;
        this.col=col;
    }

/**
 * Met à jour directement la position de l'agent sans vérification.
 * (Utilisé par exemple pour suivre un autre agent en temps réel)
 * @param lig nouvelle ligne
 * @param col nouvelle colonne
 */
    public void setLigneColonne(int lig, int col){
        this.lig=lig;
        this.col=col;
    }
}