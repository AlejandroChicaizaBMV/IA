package AGGames;

// package AGGames;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MainGames {

    public static void main(String[] args) {
        try {
            TestGameFitness test = new TestGameFitness();
            
            // Ejemplo 1: Buscar juegos de "Simulación" o "RPG", clasificación "E10+",
            // con rating mínimo de 4.5, del año "2019".
            // test.initialize("Simulación RPG", "E10+", 4.5, "2019");

            // Ejemplo 2: Buscar juegos de "Acción", con rating mínimo 4.0,
            // sin importar la clasificación ("") ni el año ("").
            test.initialize("Simulación RPG Casual", "E10+", 4.7, "2025");
            
            test.testSelectFittestGame();
            
        } catch (Exception ex) {
            Logger.getLogger(MainGames.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
