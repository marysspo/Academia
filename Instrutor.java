package src;

import java.util.ArrayList;
import java.util.List;

public class Instrutor {
    private String nome;
    private String cref;
    private String especialidade;
    private List<Aluno> alunos;
    private Instrutor mentor;

    public Instrutor() {
        this.nome =  "Desconhecido";
        this.cref = "Desconhecido";
        this.especialidade = "Desconhecida";
        this.alunos = new ArrayList<Aluno>();
        this.mentor = new Instrutor();
    }

    public Instrutor(String nome, String cref, String especialidade){
        this.nome = nome;
        this.cref = cref;
        this.especialidade = especialidade;
        this.alunos = new ArrayList<>();
        this.mentor = new Instrutor();
    }

    public String getNome() {
        return nome;
    }
    public String getCref() {
        return cref;
    }
    public String getEspecialidade() {
        return especialidade;
    }
    public List<Aluno> getAlunos() {
        return alunos;
    }
    public Instrutor getMentor() {
        return mentor;
    }

    public void adcionarAluno(Aluno aluno){
        alunos.add(aluno);
    }

    public void removerAluno(Aluno aluno){
        alunos.remove(aluno);
    }

    public void setMentor(Instrutor mentor){
        this.mentor = mentor;
    }

    public String getResumo() {
        StringBuilder res = new StringBuilder();
        res.append("Nome: ").append(this.nome)
           .append("\nCREF: ").append(this.cref)
           .append("\nEspecialidade: ").append(this.especialidade)
           .append("\nMentor: ").append(this.mentor)
           .append("\nAlunos: ");

        if (alunos.isEmpty()) {
            res.append("Nenhum aluno encontrado");
        } else {
            for (Aluno a : alunos) {
                res.append("\n - ").append(a.getNome());
            }
        }

        return res.toString();
    }
}
