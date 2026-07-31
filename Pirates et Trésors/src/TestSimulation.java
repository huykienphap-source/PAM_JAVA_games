//KIEN Le Dang Huy TestSimulation
/**
 * @author KIEN Le Dang Huy
 * Classe de test de la simulation.
 * 
 * Cette classe permet d'exécuter plusieurs scénarios
 * de simulation avec différents paramètres :
 * - petite simulation
 * - simulation moyenne
 * - grande simulation
 * 
 * Elle affiche également les statistiques globales
 * générées par StatManager.
 */
public class TestSimulation{
/**
 * Point d'entrée du programme.
 * Lance plusieurs simulations de test.
 */
    public static void main(String[] args){
        /*
        //Petit test
        System.out.println("===== TEST 1: PETITE SIMULATION =====");
        Simulation sim1 = new Simulation(5, 5, 4, 8);
        sim1.simulation(5);
        System.out.println("Les infos à voir:");
        StatManager.getInstance().affichage();
        */

        /*
        //Moyenne test
        System.out.println("\n===== TEST 2: MOYENNE SIMULATION =====");
        Simulation sim2 = new Simulation(10, 10, 6, 10);
        sim2.simulation(10);
        System.out.println("Les infos à voir:");
        StatManager.getInstance().affichage();
        */

        
        //Grande test
        System.out.println("\n===== TEST 3: GRANDE SIMULATION =====");
        Simulation sim3 = new Simulation(10, 10, 10, 30);
        sim3.simulation(11);
        System.out.println("Les infos à voir:");
        StatManager.getInstance().affichage();
        
    }
}