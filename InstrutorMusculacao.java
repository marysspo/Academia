package src;

public class InstrutorMusculacao extends Instrutor{
    public InstrutorMusculacao(String nome, String cref) {
        super(nome, cref, "Musculação");
    }

    @Override
    public String getResumo() {
        return super.getResumo() + "Instrutor especializado em hipertrofia muscular";
    }
    @Override
    public String toString() {
        return getResumo();
    }
}
