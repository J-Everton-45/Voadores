import java.util.Random;

public class VoadoresMAin {
    public static void main(String[] args){
        Voador qqVoador = recebeVoador();
        qqVoador.voar();
        qqVoador.planar();
        qqVoador.pousar();
    }

    private static Voador recebeVoador() {
        Random random = new Random();
        if (random.nextBoolean()) {
            return new GalinhaVoadora();
        }else{
            return new Drone("do tipo bom");
        }
    }
}
