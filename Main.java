package src;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner lendo = new Scanner(System.in);

        ArrayList<Aluno> alunos = new ArrayList<>();
        ArrayList<Instrutor> instrutores = new ArrayList<>();
        ArrayList<PlanoTreino> planoTreinos = new ArrayList<>();

        String menu = """
                Menu do programa:
                1 - Criar Aluno;
                2 - Criar Instrutor;
                3 - Criar Plano de Treino;
                4 - Criar Exercicios;
                5 - Ativar plano de treino;
                6 - Desativar plano de treino;
                7 - Adcionar Aluno no Instrutor;
                8 - Remover Aluno no Instrutor;
                9 - Adcionar Mentor no Instrutor;
                10 - Resumo;
                11 - Testar Instrutor Especializado e Aluno VIP;
                12 - Fechar programa;""";

        int op = -1;

        while (op != 12) {
            System.out.println(menu);
            op = lendo.nextInt();
            lendo.nextLine();

            switch (op) {
                case 1: // Criar Aluno comum
                    System.out.println("Digite o nome do aluno:");
                    String nomea = lendo.nextLine();
                    System.out.println("Digite a matricula do aluno:");
                    double matricula = lendo.nextDouble();
                    System.out.println("Digite o peso do aluno:");
                    double peso = lendo.nextDouble();
                    System.out.println("Digite a altura do aluno:");
                    double altura = lendo.nextDouble();
                    System.out.println("Digite a idade:");
                    int idade = lendo.nextInt();
                    lendo.nextLine();

                    Aluno al = new Aluno(nomea, matricula, idade, peso, altura);
                    alunos.add(al);
                    System.out.println("Aluno adicionado com sucesso!");
                    break;

                case 2: // Criar Instrutor comum
                    System.out.println("Digite o nome do Instrutor:");
                    String nomei = lendo.nextLine();
                    System.out.println("Registro profissional:");
                    String cref = lendo.nextLine();
                    System.out.println("Digite a especialidade do Instrutor:");
                    String especialidade = lendo.nextLine();

                    Instrutor ins = new Instrutor(nomei, cref, especialidade);
                    instrutores.add(ins);
                    System.out.println("Instrutor adicionado com sucesso!");
                    break;

                case 3: // Criar Plano de Treino
                    if (alunos.isEmpty()) {
                        System.out.println("Não há alunos cadastrados.");
                        break;
                    }
                    System.out.println("Escolha o aluno para criar o plano de treino:");
                    for (int i = 0; i < alunos.size(); i++) {
                        System.out.println((i + 1) + " - " + alunos.get(i).getNome());
                    }
                    int alunoIndex = lendo.nextInt() - 1;
                    lendo.nextLine();

                    System.out.println("Digite a descrição do treino:");
                    String descricao = lendo.nextLine();
                    System.out.println("Digite o nível do treino:");
                    int nivel = lendo.nextInt();
                    lendo.nextLine();
                    System.out.println("O treino está ativo? (sim/nao):");
                    boolean ativo = lendo.nextLine().equalsIgnoreCase("sim");

                    PlanoTreino plano = new PlanoTreino(descricao, nivel, ativo);
                    alunos.get(alunoIndex).addPlanoTreino(plano);
                    planoTreinos.add(plano);
                    System.out.println("Plano de treino adicionado!");
                    break;

                case 4: // Criar Exercício
                    if (planoTreinos.isEmpty()) {
                        System.out.println("Não há planos de treino cadastrados.");
                        break;
                    }
                    System.out.println("Escolha o plano de treino para adicionar exercício:");
                    for (int i = 0; i < planoTreinos.size(); i++) {
                        System.out.println((i + 1) + " - " + planoTreinos.get(i).getDescricao());
                    }
                    int planoIndex = lendo.nextInt() - 1;
                    lendo.nextLine();

                    System.out.println("Digite o nome do exercício:");
                    String nomee = lendo.nextLine();
                    System.out.println("Digite o número de séries:");
                    int series = lendo.nextInt();
                    System.out.println("Digite o número de repetições:");
                    int reps = lendo.nextInt();
                    System.out.println("Digite a carga:");
                    double carga = lendo.nextDouble();
                    lendo.nextLine();

                    Exercicios ex = new Exercicios(nomee, series, reps, carga);
                    planoTreinos.get(planoIndex).addExercicio(ex);
                    System.out.println("Exercício adicionado!");
                    break;

                case 5: // Ativar plano de treino
                    if (planoTreinos.isEmpty()) {
                        System.out.println("Não há planos de treino cadastrados.");
                        break;
                    }
                    System.out.println("Escolha o plano para ativar:");
                    for (int i = 0; i < planoTreinos.size(); i++) {
                        System.out.println((i + 1) + " - " + planoTreinos.get(i).getDescricao());
                    }
                    int ativarIndex = lendo.nextInt() - 1;
                    planoTreinos.get(ativarIndex).ativar();
                    break;

                case 6: // Desativar plano de treino
                    if (planoTreinos.isEmpty()) {
                        System.out.println("Não há planos de treino cadastrados.");
                        break;
                    }
                    System.out.println("Escolha o plano para desativar:");
                    for (int i = 0; i < planoTreinos.size(); i++) {
                        System.out.println((i + 1) + " - " + planoTreinos.get(i).getDescricao());
                    }
                    int desativarIndex = lendo.nextInt() - 1;
                    planoTreinos.get(desativarIndex).desativar();
                    break;

                case 7: // Adicionar Aluno no Instrutor
                    if (instrutores.isEmpty() || alunos.isEmpty()) {
                        System.out.println("Não há instrutores ou alunos cadastrados.");
                        break;
                    }
                    System.out.println("Escolha o instrutor:");
                    for (int i = 0; i < instrutores.size(); i++) {
                        System.out.println((i + 1) + " - " + instrutores.get(i).getNome());
                    }
                    int insIndex = lendo.nextInt() - 1;
                    lendo.nextLine();

                    System.out.println("Escolha o aluno:");
                    for (int i = 0; i < alunos.size(); i++) {
                        System.out.println((i + 1) + " - " + alunos.get(i).getNome());
                    }
                    int alIndex = lendo.nextInt() - 1;
                    lendo.nextLine();

                    instrutores.get(insIndex).adcionarAluno(alunos.get(alIndex));
                    alunos.get(alIndex).setInstrutor(instrutores.get(insIndex));
                    System.out.println("Aluno associado ao instrutor!");
                    break;

                case 8: // Remover Aluno do Instrutor
                    if (instrutores.isEmpty()) {
                        System.out.println("Não há instrutores cadastrados.");
                        break;
                    }
                    System.out.println("Escolha o instrutor:");
                    for (int i = 0; i < instrutores.size(); i++) {
                        System.out.println((i + 1) + " - " + instrutores.get(i).getNome());
                    }
                    int remIndex = lendo.nextInt() - 1;
                    lendo.nextLine();

                    System.out.println("Escolha o aluno:");
                    for (int i = 0; i < alunos.size(); i++) {
                        System.out.println((i + 1) + " - " + alunos.get(i).getNome());
                    }
                    int remAlIndex = lendo.nextInt() - 1;
                    lendo.nextLine();

                    instrutores.get(remIndex).removerAluno(alunos.get(remAlIndex));
                    System.out.println("Aluno removido do instrutor!");
                    break;

                case 9: // Associar mentor
                    if (instrutores.size() < 2) {
                        System.out.println("É necessário ter pelo menos 2 instrutores.");
                        break;
                    }
                    System.out.println("Escolha o instrutor que receberá o mentor:");
                    for (int i = 0; i < instrutores.size(); i++) {
                        System.out.println((i + 1) + " - " + instrutores.get(i).getNome());
                    }
                    int instrutorIndex = lendo.nextInt() - 1;
                    lendo.nextLine();

                    System.out.println("Escolha o instrutor que será mentor:");
                    for (int i = 0; i < instrutores.size(); i++) {
                        if (i != instrutorIndex) System.out.println((i + 1) + " - " + instrutores.get(i).getNome());
                    }
                    int mentorIndex = lendo.nextInt() - 1;
                    lendo.nextLine();

                    if (instrutorIndex == mentorIndex) {
                        System.out.println("Um instrutor não pode ser mentor de si mesmo!");
                    } else {
                        instrutores.get(instrutorIndex).setMentor(instrutores.get(mentorIndex));
                        System.out.println("Mentor associado com sucesso!");
                    }
                    break;

                case 10: // Mostrar resumos
                    System.out.println("Escolha o resumo:");
                    System.out.println("1 - Alunos");
                    System.out.println("2 - Instrutores");
                    int res = lendo.nextInt();
                    lendo.nextLine();

                    if (res == 1) {
                        for (Aluno a : alunos) {
                            System.out.println(a.getResumo());
                            System.out.println("----");
                        }
                    } else if (res == 2) {
                        for (Instrutor i : instrutores) {
                            System.out.println(i.getResumo());
                            System.out.println("----");
                        }
                    }
                    break;

                case 11:
                    System.out.println("\n--- Teste Instrutor Especializado ---");
                    InstrutorMusculacao instrutorMuscu = new InstrutorMusculacao("Carlos", "CREF12345");
                    InstrutorPilates instrutorPilates = new InstrutorPilates("Ana", "CREF67890");
                    System.out.println(instrutorMuscu);
                    System.out.println(instrutorPilates);

                    System.out.println("\n--- Teste Aluno VIP ---");
                    AlunoVip alunoVip = new AlunoVip("Lucas", 123, 25, 70.0, 1.75, 50.0);
                    System.out.println(alunoVip);
                    break;

                case 12:
                    System.out.println("Encerrando programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        }

        lendo.close();
    }
}
