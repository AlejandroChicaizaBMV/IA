package AGGames;

import AGGames.Games;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jgap.FitnessFunction;
import org.jgap.IChromosome;
import org.jgap.impl.IntegerGene;

public class GameFitnessFunction extends FitnessFunction {    
    
    List games = new ArrayList();
    List genres = new ArrayList();
    private String desiredRating;
    private double minPlayStoreRating;
    private String desiredYear;
    
    public GameFitnessFunction(List games, List genres, String rating, double minPlayStoreRating, String year) {
        this.games = games;
        this.genres = genres;
        this.desiredRating = rating;
        this.minPlayStoreRating = minPlayStoreRating;
        this.desiredYear = year;
    }

    @Override
    protected double evaluate(IChromosome chromosome) {
        int index = (Integer) chromosome.getGene(0).getAllele();
        Games game = (Games) games.get(index);

        // --- 1. FILTROS ESTRICTOS (descalifican el juego) ---

        // Filtro A: Si el rating es menor al mínimo, es inútil.
        if (game.getPlayStoreRating() < this.minPlayStoreRating) {
            return 0.0;
        }

        // Filtro B: Debe coincidir al menos un género.
        double genreScore = getGenreScore(game);
        if (genreScore == 0) {
            // Si no coincide ni un género de la lista, no nos interesa.
            return 0.0;
        }

        // --- 2. SISTEMA DE BONIFICACIONES ---

        // El puntaje base es el rating de la Play Store.
        double baseScore = game.getPlayStoreRating();
        
        // Inicializamos los bonos
        double ratingScore = 0.0;
        double yearScore = 0.0;
        double playStoreRatingScore = 0.0; // <-- NUEVO BONO

        // Bono por Rating ("E", "T", "M")
        if (this.desiredRating != null && !this.desiredRating.isEmpty()) {
            if (game.getRating().equals(this.desiredRating)) {
                ratingScore = 1.0; // ¡Bono de +1.0!
            }
        }
        
        // Bono por Año
        if (this.desiredYear != null && !this.desiredYear.isEmpty()) {
            if (game.getYear().equals(this.desiredYear)) {
                yearScore = 1.0; // ¡Bono de +1.0!
            }
        }
        
        // Bono por PlayStoreRating (COINCIDENCIA EXACTA)
        // Solo si el usuario especificó un rating (es mayor que 0)
        if (this.minPlayStoreRating > 0.0) {
            // Comparamos si el rating del juego es EXACTAMENTE el que se busca
            if (game.getPlayStoreRating() == this.minPlayStoreRating) {
                playStoreRatingScore = 1.0; // ¡Bono de +1.0!
            }
        }


        // --- 3. CÁLCULO FINAL ---
        // Fitness = Base + Bonos (Género, Rating, Año, PlayStore)
        return baseScore + genreScore + ratingScore + yearScore + playStoreRatingScore;
    }

    private double getGenreScore(Games game) {
        double genreScore = 0;
        Iterator it = this.genres.iterator();

        while (it.hasNext()) {
            String genre = (String) it.next();
            if (game.getGenre().contains(genre)) {
                genreScore = genreScore + 1;
            }
        }
        return genreScore;
    }

}
