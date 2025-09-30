package src;

public class InstrutorPilates extends Instrutor{
    public InstrutorPilates(String nome, String cref) {
        super(nome, cref, "Pilates");
    }

    @Override
    public String getResumo() {
        return super.getResumo() + "Instrutor especializado em pilates";
    }
    @Override
    public String toString() {
        return getResumo();
    }
}
