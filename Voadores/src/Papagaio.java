import com.sun.security.jgss.GSSUtil;

public class Papagaio implements Voador {
    private boolean falante;

    public boolean isFalante() {
        return falante;
    }

    public void setFalante(boolean falante) {
        this.falante = falante;
    }

    @Override
    public double voar() {
        System.out.println("Voa papagaio");
        return 0;
    }

    @Override
    public double planar() {
        System.out.println("Plana papagaio");
        return 0;
    }

    @Override
    public boolean pousar() {
        System.out.println("Pousa papagaio");
        return false;
    }

    public void falaPapagaio(){
        if (falante){
            System.out.println("Fala papagaio");
        } else {
            System.out.println("Papagaio mudo");
        }
    }
}
