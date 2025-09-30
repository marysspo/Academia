package src;

import java.util.ArrayList;
import java.util.List;

public class Aluno {
    private String nome;
    private double matricula;
    private int idade;
    private double peso;
    private double altura;
    private Instrutor instrutor;
    private List<PlanoTreino> planoTreinos;

    public Aluno() {
        this.nome = "Deconhecido";
        this.matricula = 0;
        this.idade = 0;
        this.peso = 0;
        this.altura = 0;
        this.instrutor = new Instrutor();
        this.planoTreinos = new ArrayList<PlanoTreino>();
    }

    public Aluno(String nome, double matricula, int idade, double peso, double altura) {
        this.nome = nome;
        this.matricula = matricula;
        if (idade<0) {
            throw new IllegalArgumentException("Idade não pode ser negativa");
        }
        this.idade = idade;
        this.peso = peso;
        this.altura = altura;
        this.instrutor = new Instrutor();
        this.planoTreinos = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }
    public double getMatricula() {
        return matricula;
    }
    public int getIdade() {
        return idade;
    }
    public double getPeso() {
        return peso;
    }
    public double getAltura() {
        return altura;
    }
    public Instrutor getInstrutor() {
        return instrutor;
    }

    public void setInstrutor(Instrutor instrutor) {
        this.instrutor = instrutor;
    }

    public void addPlanoTreino(PlanoTreino planoTreino) {
        this.planoTreinos.add(planoTreino);
    }

    public String getResumo() {
        StringBuilder resa = new StringBuilder();
        resa.append("Nome: ").append(this.nome)
            .append("\nMatricula: ").append(this.matricula)
            .append("\nIdade: ").append(this.idade)
            .append("\nPeso: ").append(this.peso)
            .append("\nAltura: ").append(this.altura)
            .append("\nInstrutor: ").append(this.instrutor)
            .append("\nPlano de Treino: ");

        for (PlanoTreino p : planoTreinos) {
            resa.append("\n---\n").append(p.getResumo());
        }

        return resa.toString();
    }
}
