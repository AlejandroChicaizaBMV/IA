package AGGames;

import AGGames.Games;
import java.util.ArrayList;

import java.util.List;
import java.util.StringTokenizer;
import org.jgap.Chromosome;
import org.jgap.Configuration;
import org.jgap.DefaultFitnessEvaluator;
import org.jgap.Gene;
import org.jgap.Genotype;
import org.jgap.IChromosome;
import org.jgap.impl.DefaultConfiguration;
import org.jgap.impl.IntegerGene;
import org.jgap.impl.SwappingMutationOperator;

public class TestGameFitness {

    private Configuration conf;
    private GameFitnessFunction fitnessFunction = null;
    public List games = new ArrayList();
    public List genres = new ArrayList();
    private String desiredRating;
    private double minPlayStoreRating;
    private String desiredYear;
    private static final int MAX_ALLOWED_EVOLUTIONS = 15;
    private Chromosome gameChromosome = null;

    public void initialize(String gameType, String rating, double playStoreRating, String year) throws Exception {
        this.desiredRating = rating;
        this.minPlayStoreRating = playStoreRating;
        this.desiredYear = year;
        
        StringTokenizer st = new StringTokenizer(gameType);
        while (st.hasMoreElements()) {
            String genre = st.nextToken();
            genres.add(genre);
        }

        games = this.loadGames();

        conf = new DefaultConfiguration();
        conf.setPopulationSize(10);
        fitnessFunction = new GameFitnessFunction(games, genres, desiredRating, minPlayStoreRating, desiredYear);
        conf.setFitnessFunction(fitnessFunction);
        Gene[] gameGenes = new Gene[1];
        gameGenes[0] = new IntegerGene(conf, 0, games.size() - 1);
        gameGenes[0].setAllele(0);
        gameChromosome = new Chromosome(conf, gameGenes);
        conf.setSampleChromosome(gameChromosome);
    }

private List loadGames() {
    List list = new ArrayList();

    Games game1 = new Games();
    game1.setName("Genshin Impact");
    // Los ratings de la Play Store son sobre 5 estrellas
    game1.setPlayStoreRating(4.5); 
    List genre1 = new ArrayList();
    genre1.add("RPG");
    genre1.add("Acción");
    genre1.add("Mundo abierto");
    game1.setGenre(genre1);
    // Clasificación de contenido ESRB (T = Teen)
    game1.setRating("T"); 
    game1.setYear("2020");

    Games game2 = new Games();
    game2.setName("Call of Duty: Mobile");
    game2.setPlayStoreRating(4.2);
    List genre2 = new ArrayList();
    genre2.add("Acción");
    genre2.add("Shooter");
    game2.setGenre(genre2);
    game2.setRating("M"); // M = Mature 17+
    game2.setYear("2019");

    Games game3 = new Games();
    game3.setName("Clash of Clans");
    game3.setPlayStoreRating(4.6);
    game3.setYear("2013");
    List genre3 = new ArrayList();
    genre3.add("Estrategia");
    game3.setGenre(genre3);
    game3.setRating("E10+"); // E10+ = Everyone 10+

    Games game4 = new Games();
    game4.setName("Candy Crush Saga");
    game4.setPlayStoreRating(4.4);
    List genre4 = new ArrayList();
    genre4.add("Casual");
    genre4.add("Puzzle");
    game4.setGenre(genre4);
    game4.setRating("E"); // E = Everyone
    game4.setYear("2012");

    Games game5 = new Games();
    game5.setName("Subway Surfers");
    game5.setPlayStoreRating(4.6);
    List genre5 = new ArrayList();
    genre5.add("Arcade");
    genre5.add("Acción");
    game5.setGenre(genre5);
    game5.setRating("E");
    game5.setYear("2012");

    Games game6 = new Games();
    game6.setName("Stardew Valley");
    game6.setPlayStoreRating(4.7);
    List genre6 = new ArrayList();
    genre6.add("RPG");
    genre6.add("Simulación");
    genre6.add("Casual");
    game6.setGenre(genre6);
    game6.setRating("E10+");
    game6.setYear("2019");

    Games game7 = new Games();
    game7.setName("Pokémon GO");
    game7.setPlayStoreRating(4.2);
    List genre7 = new ArrayList();
    genre7.add("Aventura");
    genre7.add("AR"); // Realidad Aumentada
    game7.setGenre(genre7);
    game7.setRating("E");
    game7.setYear("2016");

    Games game8 = new Games();
    game8.setName("Brawl Stars");
    game8.setPlayStoreRating(4.3);
    List genre8 = new ArrayList();
    genre8.add("Acción");
    genre8.add("Shooter");
    genre8.add("Multijugador");
    game8.setGenre(genre8);
    game8.setRating("E10+");
    game8.setYear("2018");

    Games game9 = new Games();
    game9.setName("PUBG Mobile");
    game9.setPlayStoreRating(4.3);
    List genre9 = new ArrayList();
    genre9.add("Acción");
    genre9.add("Battle Royale");
    game9.setGenre(genre9);
    game9.setRating("M");
    game9.setYear("2018");

    Games game10 = new Games();
    game10.setName("The Sims Mobile");
    game10.setPlayStoreRating(4.0);
    List genre10 = new ArrayList();
    genre10.add("Simulación");
    genre10.add("Casual");
    game10.setGenre(genre10);
    game10.setRating("T");
    game10.setYear("2018");

    Games game11 = new Games();
    game11.setName("Among Us");
    game11.setPlayStoreRating(3.6);
    List genre11 = new ArrayList();
    genre11.add("Casual");
    genre11.add("Multijugador");
    game11.setGenre(genre11);
    game11.setRating("E10+");
    game11.setYear("2018");

    Games game12 = new Games();
    game12.setName("Roblox");
    game12.setPlayStoreRating(4.4);
    List genre12 = new ArrayList();
    genre12.add("Aventura");
    genre12.add("Mundo abierto");
    game12.setGenre(genre12);
    game12.setRating("T");
    game12.setYear("2012");

    Games game13 = new Games();
    game13.setName("Minecraft");
    game13.setPlayStoreRating(4.6);
    List genre13 = new ArrayList();
    genre13.add("Aventura");
    genre13.add("Simulación");
    game13.setGenre(genre13);
    game13.setRating("E10+");
    game13.setYear("2011");

    Games game14 = new Games();
    game14.setName("MARVEL Contest of Champions");
    game14.setPlayStoreRating(4.1);
    List genre14 = new ArrayList();
    genre14.add("Acción");
    genre14.add("Lucha");
    game14.setGenre(genre14);
    game14.setRating("T");
    game14.setYear("2014");

    Games game15 = new Games();
    game15.setName("Angry Birds 2");
    game15.setPlayStoreRating(4.4);
    List genre15 = new ArrayList();
    genre15.add("Casual");
    genre15.add("Puzzle");
    game15.setGenre(genre15);
    game15.setRating("E");
    game15.setYear("2015");

    list.add(game1);
    list.add(game2);
    list.add(game3);
    list.add(game4);
    list.add(game5);
    list.add(game6);
    list.add(game7);
    list.add(game8);
    list.add(game9);
    list.add(game10);
    list.add(game11);
    list.add(game12);
    list.add(game13);
    list.add(game14);
    list.add(game15);

    return list;
}

    public void testSelectFittestGame() throws Exception {
        Genotype population = Genotype.randomInitialGenotype(conf);
        IChromosome bestSolutionSoFar = gameChromosome;
        for (int i = 0; i < MAX_ALLOWED_EVOLUTIONS; i++) {
            population.evolve(10);
            IChromosome candidateBestSolution = population.getFittestChromosome();
            if (candidateBestSolution.getFitnessValue() > bestSolutionSoFar.getFitnessValue()) {
                bestSolutionSoFar = candidateBestSolution;

            }
        }
        printSolution(bestSolutionSoFar, games);
    }

    public void printSolution(IChromosome solution, List games) {
        System.out.println("------------------------------------------------------------------------------------------------------------------");
        System.out.println("Valor del Fitness: " + solution.getFitnessValue());

        for (int i = 0; i < solution.size(); i++) {
            int index = (Integer) solution.getGene(i).getAllele();
            Games game = (Games) games.get(index);
            System.out.println(game.toString());
        }
        System.out.println("-------------------------------------------------------------------------------------------------------------------");
    }
}
