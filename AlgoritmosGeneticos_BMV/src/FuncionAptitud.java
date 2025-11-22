import org.jgap.FitnessFunction;
import org.jgap.IChromosome;

public class FuncionAptitud extends FitnessFunction{

    @Override
    protected double evaluate(IChromosome ic) {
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

        return 1 - Math.tanh(vX);
    }
    
}
