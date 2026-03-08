public class Libelula implements Voador{
    private String cor;

    public Libelula(String cor) {
        super();
        this.cor = cor;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    @Override
    public double voar() {
        System.out.println("Voa libelula");
        return 0;
    }

    @Override
    public double planar() {
        System.out.println("Plana libelula");
        return 0;
    }

    @Override
    public boolean pousar() {
        System.out.println("Pousa libelula");
        return false;
    }
}
