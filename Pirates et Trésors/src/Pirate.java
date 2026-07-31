//KIEN Le Dang Huy Pirate
/**
 * @author KIEN Le Dang Huy
 * Classe représentant une Pirate.
 * Une pirate peut se déplacer, collecter des trésors et subir des dégâts causés par des bombes.
 * Il peut également être arrêté par un marine.
 */
public class Pirate extends Agent implements Collecteur, Destructible, Arrestable{
    private int nombreOr; //nombre d'or ramassé
    private static int cpt=0;
    private final int numero;
    private boolean estCapture;
    private Marine porteur;

/**
 * Constructeur du Pirate.
 * @param lig ligne initiale
 * @param col colonne initiale
 * @param terrain terrain de la simulation
 * @param simulation simulation associée
 */
    public Pirate(int lig, int col, Terrain terrain, Simulation simulation){
        super(lig, col, 50, terrain, simulation); //par défaut pirate a health=50
        this.nombreOr=0;
        ++cpt;
        StatManager.getInstance().addNbPirate();
        this.numero=cpt;
    }

/**
 * Permet au pirate de collecter un trésor.
 * @param quantite quantité d'or récupérée
 */
    @Override
    public void collecterTresor(int quantite){
        nombreOr+=quantite;
        StatManager.getInstance().addOr(quantite);
        System.out.println("Pirate "+numero+" ramasse: "+quantite+" or!");
    }

    @Override
    public Pirate clone(){
        Pirate copie=new Pirate(this.lig,this.col,this.terrain,this.simulation);
        copie.health=this.health;
        copie.nombreOr=this.nombreOr;
        copie.estCapture=this.estCapture;
        copie.porteur=this.porteur;
        return copie;
    }

/**
 * Inflige des dégâts au pirate.
 * @param degats quantité de dégâts reçus
 */
    @Override
    public void subirDegats(int degats){
        health-=degats;
        StatManager.getInstance().addBombeActivee();
        System.out.println("Pirate "+numero+" subit une bombe: -"+degats+" HP!");
    }

/**
 * Arrête le pirate (appelé par un marine).
 * Le pirate perd tout son or et son HP.
 */
    @Override
    public void etreArrete(){
        nombreOr=0;
        health=0;
        StatManager.getInstance().addPirateArrete();
        System.out.println("Pirate "+numero+" arrêté!");
    }

/**
 * Indique si le pirate est encore vivant.
 * @return true si le pirate a encore le HP
 */
    @Override
    public boolean estVivante(){
        return health>0;
    }

/**
 * Une chaîne contenant l'identifiant, les coordonnées, le HP de Pirate et le nombre d'or
 * @return description du pirate (identifiant, position, HP, or)
 */
    @Override
    public String toString(){
        return "Pirate "+numero+" ("+lig+","+col+") - HP: "+health+" - Or: "+nombreOr;
    }

/**
 * Définit l'état de capture du pirate et son porteur (marine).
 * @param etat true si capturé
 * @param m marine qui transporte le pirate
 */
    public void setCapture(boolean etat, Marine m){
        this.estCapture=etat;
        this.porteur=m;
    }

/**
 * Indique si le pirate est actuellement capturé par un marine.
 * @return true si le pirate est capturé, false sinon
 */
    public boolean getCapture(){
        return estCapture;
    }

/**
 * Retourne le marine qui transporte ce pirate.
 * @return le marine porteur, ou null si le pirate n'est pas capturé
 */
    public Marine getPorteur(){
        return porteur;
    }

/**
 * Effectue une action du pirate à chaque tour :
 * déplacement, interaction avec bombe, trésor et agents.
 */
    @Override
    public void agir(){
        //si c'est mort donc rien faire
        if(!estVivante()) return;

        //déplacement aléatoire
        int nouvLig=lig;
        int nouvCol=col;
        RandomManager rm=RandomManager.getInstance();

        int dir=rm.randInt(0, 3);
        if (dir==0) nouvLig++;
        if (dir==1) nouvLig--;
        if (dir==2) nouvCol++;
        if (dir==3) nouvCol--;

        //si on fait HorsTerrainException extends RuntimeException
        /*
        if(terrain.sontValides(nouvLig, nouvCol)){
            seDeplacer(nouvLig, nouvCol);
            System.out.println("Pirate "+numero+" se déplace!");
        }else{
            System.out.println("Pirate "+numero+" reste sur même place!");
        }
        */
        //ou on peut aussi faire en gérant exception
        //dans ce cas HorsTerrainException extends Exception
        try{
            seDeplacer(nouvLig, nouvCol);
            System.out.println("Pirate "+numero+" se déplace!");
        }catch(HorsTerrainException e) {
            System.out.println("Pirate "+numero+" reste sur même place!");
        }

        //intéragir avec les ressources(trésor ou bombe)
        Ressource r=terrain.getCase(lig, col);
        if(r!=null){
            if(r instanceof Bombe){
                ((Bombe)r).interagir(this, terrain);
            }else if(r instanceof Tresor){
                ((Tresor)r).interagir(this, terrain);
            }
        }
    }
}