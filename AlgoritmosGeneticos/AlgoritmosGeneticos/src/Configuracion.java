import org.jgap.Chromosome;
import org.jgap.Configuration;
import org.jgap.Gene;
import org.jgap.Genotype;
import org.jgap.IChromosome;
import org.jgap.InvalidConfigurationException;
import org.jgap.impl.DefaultConfiguration;
import org.jgap.impl.IntegerGene;

public class Configuracion {
    
    public void configuracion_inicial (int numeroGenes, int poblacionInicial, int iteraciones, int evoluciones){
        Configuration configuracion = new DefaultConfiguration();
        FuncionAptitud fitAptitud = new FuncionAptitud();

        try {
            configuracion.setFitnessFunction(fitAptitud);
            
            Chromosome ejemplo = new Chromosome(configuracion, genesEjemplo(numeroGenes, configuracion));

            configuracion.setSampleChromosome(ejemplo);
            configuracion.setPopulationSize(poblacionInicial);
            algoritmoGenetico(iteraciones, evoluciones, configuracion);

        } catch (InvalidConfigurationException e) {
            e.printStackTrace();
        }
    }

    private void algoritmoGenetico (int iteraciones, int evoluciones, Configuration configuracion){
        Genotype poblacionInicial = poblacionInicial(configuracion);
        for (int i = 0; i < iteraciones; i++){
            IChromosome[] poblacion_por_generacion = poblacionInicial.getChromosomes();
            System.out.println("Poblacion generacion : "+i);
            mostrarTodos(poblacion_por_generacion);
            poblacionInicial.evolve(evoluciones);
            IChromosome individuo = poblacionInicial.getFittestChromosome();

            System.out.println("----Mejor individuo generación----");
            mostrar1(individuo);
        }
        
        IChromosome mejor_individuo = poblacionInicial.getFittestChromosome();
        System.out.println("----Mejor individuo----");
        mostrar1(mejor_individuo);
    }

    private void mostrarTodos (IChromosome[] ic){
        for(IChromosome IChromosome : ic){
            mostrar1(IChromosome);
        }
    }
    private void mostrar1 (IChromosome ic){
        int x1 = (int)ic.getGene(0).getAllele();
        int x2 = (int)ic.getGene(1).getAllele();
        int x3 = (int)ic.getGene(2).getAllele();
        int x4 = (int)ic.getGene(3).getAllele();
        int x5 = (int)ic.getGene(4).getAllele();
        int x6 = (int)ic.getGene(5).getAllele();
        int x7 = (int)ic.getGene(6).getAllele();
        int x8 = (int)ic.getGene(7).getAllele();
        int x9 = (int)ic.getGene(8).getAllele();
        int x10 = (int)ic.getGene(9).getAllele();
        int x11 = (int)ic.getGene(10).getAllele();
        int x12 = (int)ic.getGene(11).getAllele();
        int x13 = (int)ic.getGene(12).getAllele();
        int x14 = (int)ic.getGene(13).getAllele();
        int x15 = (int)ic.getGene(14).getAllele();
        int x16 = (int)ic.getGene(15).getAllele();
        int x17 = (int)ic.getGene(16).getAllele();
        int x18 = (int)ic.getGene(17).getAllele();
        int x19 = (int)ic.getGene(18).getAllele();
        int x20 = (int)ic.getGene(19).getAllele();


        String X = x2+""+x3+""+x4+""+x5+""+x6+""+x7+""+x8+""+x9+""+x10 +""+x11+""+x12+""+x13+""+x14+""+x15+""+x16+""+x17+""+x18+""+x19+""+x20;

        int vX = (Integer.parseInt(X, 2));


        if(x1 == 0) {
            vX = -vX;
        }

        System.out.println("("+vX+")");
    }

    private Genotype poblacionInicial (Configuration configuracion){
        Genotype poblacionInicial;
        try {
            poblacionInicial = Genotype.randomInitialGenotype(configuracion);
            return poblacionInicial;
        } catch (InvalidConfigurationException e) {
            e.printStackTrace(); 
        }
        return null; 
    }

    private Gene[] genesEjemplo(int numeroGenes, Configuration configuracion ){
        Gene[] genes = new Gene[numeroGenes];

        for (int i = 0; i < numeroGenes; i++){
            try {
                genes[i] = new IntegerGene(configuracion, 0, 1);
            } catch (Exception e) {
            }
        }
        return genes;
    }
}
