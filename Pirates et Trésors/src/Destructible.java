//KIEN Le Dang Huy Destructible
/**
 * @author KIEN Le Dang Huy
 * Interface représentant un agent pouvant subir des dégâts.
 */
public interface Destructible {
/**
 * Applique des dégâts à l'agent. 
 * @param degats quantité de dégâts subis
 */
    public void subirDegats(int degats);
}