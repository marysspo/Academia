package src;

public class AlunoVip extends Aluno{
    private double descontoMensalidade;

    public AlunoVip(String nome, double matricula, int idade, double peso, double altura, double descontoMensalidade) {
        super(nome, matricula, idade, peso, altura);
        this.descontoMensalidade = descontoMensalidade;
    }

    @Override
    public String getResumo() {
        return super.getResumo() + "\nBenefícios extras: Acesso a treinos personalizados e sala exclusiva" +
                "\nDesconto mensalidade: R$ " + descontoMensalidade;
    }

    @Override
    public String toString() {
        return getResumo();
    }
}
