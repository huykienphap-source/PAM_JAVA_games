//KIEN Le Dang Huy RandomManager
import java.util.Random;
/**
 * @author KIEN Le Dang Huy
 * Classe utilitaire gérant la génération de nombres aléatoires.
 * 
 * Cette classe suit le pattern Singleton afin d'assurer
 * qu'une seule instance de Random soit utilisée dans toute la simulation.
 */
public class RandomManager{
    //Singleton (classe d'un seul objet crée)
    private static RandomManager instance;
    private Random random;

/**
 * Constructeur privé pour empêcher l'instanciation externe.
 */
    private RandomManager(){
        random=new Random();
    }

/**
 * Retourne l'unique instance de RandomManager.
 * @return instance unique de RandomManager
 */
    public static RandomManager getInstance(){
        if(instance==null){
            instance=new RandomManager();
        }
        return instance;
    }

/**
 * Génère un entier aléatoire dans l'intervalle [min, max].
 * @param min borne inférieure
 * @param max borne supérieure
 * @return entier aléatoire entre min et max inclus
 * @throws IllegalArgumentException si min > max
 */
    //Intervalle: [min,max]
    public int randInt(int min, int max) throws IllegalArgumentException{
        if(min>max){
            throw new IllegalArgumentException("min > max");
        }
        return random.nextInt(max-min+1)+min;
    }

/**
 * Génère une valeur booléenne aléatoire (50% true / 50% false). 
 * @return valeur booléenne aléatoire
 */
    //Vrai/Faux 50%-50%
    public boolean randBool(){
        return random.nextBoolean();
    }
}