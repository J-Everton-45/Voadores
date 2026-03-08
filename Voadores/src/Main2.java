import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main2 {
    private static final int GALINHA_VOADORA=1;
    private static final int DRONE =2;
    private static final int PAPAGAIO = 3;


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        ArrayList<Voador> voadores = new ArrayList<Voador>();

        for(int i=0; i<10; i++){
            int v = rand.nextInt(1,3);
            switch(v){
                case GALINHA_VOADORA:
                    GalinhaVoadora gv = new GalinhaVoadora();
                    voadores.add(gv);
                    break;
                case DRONE:
                    Drone d = new Drone("CR7");
                    voadores.add(d);
                    break;
                case PAPAGAIO:
                    Papagaio p = new Papagaio();
                    voadores.add(p);
                    break;
            }
        }

        for (Voador v : voadores) {
            v.voar(); //chamada polimorfica
            v.planar(); // chamada polimorfica
            v.pousar(); // chamada polimorfica
        }

        sc.close();
    }
}
