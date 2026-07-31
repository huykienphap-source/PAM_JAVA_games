//KIEN Le Dang Huy Marine
import java.util.ArrayList;
/**
 * @author KIEN Le Dang Huy
 * Classe représentant un Marine.
 * Un marine peut se déplacer, arrêter des pirates et subir des dégâts causés par des bombes.
 */
public class Marine extends Agent implements Destructible{
    private final int force=2; //capacite plus fort que celle de pirate --> distance<=2 peut arrêter les pirates
    private boolean enPanne; //0 health donc le bateau est en panne --> immobile dans 1 tour
    private ArrayList<Pirate> pirateArrete;
    private static int cpt=0;
    private final int numero;


/**
 * Constructeur du Marine.
 * @param lig ligne initiale
 * @param col colonne initiale
 * @param terrain terrain de la simulation
 * @param simulation simulation associée
 */
    public Marine(int lig, int col, Terrain terrain, Simulation simulation){
        super(lig, col, 25, terrain, simulation); //par défaut marine a health=25
        this.enPanne=false;
        pirateArrete=new ArrayList<Pirate>();
        ++cpt;
        StatManager.getInstance().addNbMarine();
        this.numero=cpt;
    }

/**
 * Une chaîne contenant l'identifiant, les coordonnées, le HP de Marine et les pirates arrêtés
 * @return description du marine (identifiant, position, HP)
 */
    @Override
    public String toString(){
        String s="Marine "+numero+" ("+lig+","+col+") - HP: "+health+":\n";
        for(Pirate p:pirateArrete){
            s+="\t"+p+"\n";
        }
        return s;
    }

    @Override
    public Marine clone(){
        Marine copie=new Marine(this.lig,this.col,this.terrain,this.simulation);
        copie.health=this.health;
        copie.enPanne=this.enPanne;
        copie.pirateArrete = new ArrayList<>();
        for(Pirate p : pirateArrete){
            Pirate pc = p.clone();
            pc.setCapture(true, copie);
            copie.pirateArrete.add(pc);
        }
        return copie;
    }

/**
 * Inflige des dégâts au marine.
 * @param degats quantité de dégâts reçus
 */
    @Override
    public void subirDegats(int degats){
        health-=degats;
        StatManager.getInstance().addBombeActivee();
        if(health<=0){
            enPanne=true;
            StatManager.getInstance().addNbEnPanne();
        }
    }

/**
 * Effectue une action du marine à chaque tour :
 * déplacement, interaction avec bombe et agents.
 */
    @Override
    public void agir(){
        if(enPanne){
            //immobile dans 1 tour
            System.out.println("Marine "+numero+" est en panne!");
            health=25; //reset health=25 (comme par défaut)
            enPanne=false;
            return;
        }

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
            System.out.println("Marine "+numero+" se déplace!");
        }else{
            System.out.println("Marine "+numero+" reste sur même place!");
        }
        */
        //ou on peut aussi faire en gérant exception
        //dans ce cas HorsTerrainException extends Exception
        try{
            seDeplacer(nouvLig, nouvCol);
            System.out.println("Marine "+numero+" se déplace!");
        }catch(HorsTerrainException e) {
            System.out.println("Marine "+numero+" reste sur même place!");
        }


        //intéragir avec les ressources(bombe)
        Ressource r = terrain.getCase(lig, col);
        if(r!=null){
            if(r instanceof Bombe){
                ((Bombe)r).interagir(this, terrain);
            }
        }

        //intéragir avec les autres agents(pirate)
        //si possible (health>0)
        for(Agent a:simulation.getAgents()){
            double d=distance(a.getLigne(), a.getColonne());
            //faire comme cela au lieu de faire le cast
            if(a instanceof Arrestable ar && d<=force && ar.estVivante()){
                ar.etreArrete();

                Pirate p=(Pirate)ar;
                pirateArrete.add(p);
                p.setCapture(true, this);
            }
        }
    }
}