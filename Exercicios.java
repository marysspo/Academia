package src;

public class Exercicios {
    private String nome;
    private int series;
    private int repeticoes;
    private double carga;

    public Exercicios() {
        this.nome = "Desconhecido";
        this.series = 0;
        this.repeticoes = 0;
        this.carga = 0;
    }

    public Exercicios(String nome, int series, int repeticoes, double carga) {
        this.nome = nome;
        this.series = series;
        this.repeticoes = repeticoes;
        this.carga = carga;
    }

    public String getResumo() {
        StringBuilder ress = new StringBuilder();
        ress.append("Nome: ").append(this.nome)
            .append("\nSérie: ").append(this.series)
            .append("\nRepetições: ").append(this.repeticoes)
            .append("\nCargas: ").append(this.carga);

        return ress.toString();
    }
}
