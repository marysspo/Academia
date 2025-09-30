package src;

import java.util.ArrayList;
import java.util.List;

public class PlanoTreino {
    private String descricao;
    private int nivel;
    private boolean ativo;
    private List<Exercicios> exercicios;

    public PlanoTreino() {
        this.descricao = "Sem descrição";
        this.nivel = 0;
        this.ativo = false;
        this.exercicios = new ArrayList<>();
    }

    public PlanoTreino(String descricao, int nivel, boolean ativo) {
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("Descrição não pode ser vazia");
        }
        this.descricao = descricao;
        this.nivel = nivel;
        this.ativo = ativo;
        this.exercicios = new ArrayList<>();
    }

    public String getDescricao() {
        return descricao;
    }
    public int getNivel() {
        return nivel;
    }
    public boolean isAtivo() {
        return ativo;
    }
    public List<Exercicios> getExercicios() {
        return exercicios;
    }

    public boolean ativar() {
        if (ativo) {
            System.out.println("O treino já está ativado!");
        } else  {
            this.ativo = true;
            System.out.println("O plano foi ativado!");
        }
        return this.ativo;
    }

    public boolean desativar() {
        if (!ativo) {
            System.out.println("O treino já está desativado!");
        } else  {
            this.ativo = false;
            System.out.println("O plano foi desativado!");
        }
        return this.ativo;
    }

    public void addExercicio(Exercicios exercicio) {
        exercicios.add(exercicio);
    }

    public String listaExercicios() {
        if (exercicios.isEmpty()) {
            System.out.println("Nenhum exercicio foi encontrado.");
        }

        StringBuilder ree = new StringBuilder();

        for (Exercicios e : exercicios) {
            ree.append(e.getResumo()).append("\n...\n");
        }
        return ree.toString();
    }

    public String getResumo() {
        StringBuilder respl =  new StringBuilder();
        respl.append("Descrição: ").append(this.descricao)
             .append("\nNivel: ").append(this.nivel)
             .append("\nAtivo: ").append(this.ativo)
             .append("\nExercicios: ").append(listaExercicios());

        return respl.toString();
    }
}
