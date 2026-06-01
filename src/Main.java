import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcaoAluno;
        List<String> alunos = new ArrayList<>();

        do {
            System.out.println("""
                    ====MATRICULA DO ALUNO====
                    1 - Matricular aluno
                    2 - alunos matriculados
                    3 - remover aluno
                    4 - Adicionar uma nova disciplina
                    5 - sair
                    
                    ==== Digite a opção desejada ====""");
            opcaoAluno = sc.nextInt();
            sc.nextLine();
            switch (opcaoAluno) {
                case 1:
                    String continuar;

                    do {
                        int cargaTotal = 0;
                        String disciplinasAluno = "";

                        System.out.println("Digite o nome do aluno:");
                        String nomeAluno = sc.nextLine();

                        System.out.println("Digite a idade do aluno:");
                        int idade = sc.nextInt();
                        sc.nextLine();

                        String outraDisciplina;

                        do {

                            System.out.println("""
                    
                    ===== DISCIPLINAS =====
                    1 - Matemática Básica | 40 horas | Livre
                    2 - Programação Java | 60 horas | Idade mínima: 14
                    3 - Física Experimental | 50 horas | Idade mínima: 15
                    4 - Inglês Intermediário | 45 horas | Idade mínima: 12
                    5 - Robótica | 70 horas | Idade mínima: 16
                    """);

                            System.out.println("Escolha a disciplina:");
                            int disciplina = sc.nextInt();
                            sc.nextLine();

                            boolean podeMatricular = false;
                            String nomeDisciplina = "";
                            int cargaHoraria = 0;

                            switch (disciplina) {

                                case 1:
                                    nomeDisciplina = "Matemática Básica";
                                    cargaHoraria = 40;
                                    podeMatricular = true;
                                    break;

                                case 2:
                                    nomeDisciplina = "Programação Java";
                                    cargaHoraria = 60;

                                    if (idade >= 14) {
                                        podeMatricular = true;
                                    }
                                    break;

                                case 3:
                                    nomeDisciplina = "Física Experimental";
                                    cargaHoraria = 50;

                                    if (idade >= 15) {
                                        podeMatricular = true;
                                    }
                                    break;

                                case 4:
                                    nomeDisciplina = "Inglês Intermediário";
                                    cargaHoraria = 45;

                                    if (idade >= 12) {
                                        podeMatricular = true;
                                    }
                                    break;

                                case 5:
                                    nomeDisciplina = "Robótica";
                                    cargaHoraria = 70;

                                    if (idade >= 16) {
                                        podeMatricular = true;
                                    }
                                    break;

                                default:
                                    System.out.println("Disciplina inválida!");
                            }

                            if (podeMatricular) {
                                if (!disciplinasAluno.contains(nomeDisciplina)) {

                                    disciplinasAluno += nomeDisciplina + " , ";
                                    cargaTotal += cargaHoraria;

                                    System.out.println("Disciplina matriculada!");
                                }else {
                                    System.out.println("Aluno ja matriculado nesse curso!");
                                }
                            } else {


                                if (disciplina >= 1 && disciplina <= 5) {
                                    System.out.println("Aluno não possui idade mínima.");
                                }
                            }

                            System.out.println("Deseja adicionar outra disciplina? s/n");
                            outraDisciplina = sc.nextLine();

                        } while (outraDisciplina.equalsIgnoreCase("s"));

                        alunos.add(
                                nomeAluno +
                                        " | Idade: " + idade +
                                        " | Disciplinas: " + disciplinasAluno +
                                        " | Carga total: " + cargaTotal + " horas"
                        );

                        System.out.println("Aluno matriculado com sucesso!");
                        System.out.println("Preparando comprovante...");

                        for (int i = 3; i >= 1; i--) {

                            System.out.println(i);

                            try {
                                Thread.sleep(1000);
                            } catch (InterruptedException e) {
                                System.out.println("Erro no contador.");
                            }
                        }

                        System.out.println("""
        
        ===== COMPROVANTE DE MATRÍCULA =====
        """);

                        System.out.println("Aluno: " + nomeAluno);
                        System.out.println("Idade: " + idade);
                        System.out.println("Disciplinas: " + disciplinasAluno);
                        System.out.println("Carga horária total: " + cargaTotal + " horas");

                        System.out.println("==================================\n" +
                                "Boas Aulas!");

                        System.out.println("Deseja cadastrar outro aluno? s/n");
                        continuar = sc.nextLine();

                    } while (continuar.equalsIgnoreCase("s"));

                    break;
                case 2:
                    if (alunos.isEmpty()) {
                        System.out.println("Nenhuma aluno matriculado.");
                    } else {
                        System.out.println("Listar alunos: ");
                        for (int i = 0; i < alunos.size(); i++) {
                            System.out.println((i + 1) + " - " + alunos.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.println("===== Remover Aluno =====");

                    if (alunos.isEmpty()) {
                        System.out.println("Lista vazia");
                        break;
                    }

                    for (int i = 0; i < alunos.size(); i++) {
                        System.out.println((i + 1) + " - " + alunos.get(i));
                    }

                    System.out.print("Qual aluno deseja remover?: ");
                    int indice = sc.nextInt();
                    sc.nextLine();

                    indice = indice - 1;

                    if (indice >= 0 && indice < alunos.size()) {
                        System.out.println("Removendo: " + alunos.get(indice));
                        alunos.remove(indice);
                    } else {
                        System.out.println("Índice inválido!");
                    }
                    break;
                case 4:
                    if (alunos.isEmpty()) {
                        System.out.println("Nenhum aluno matriculado.");
                        break;
                    }

                    System.out.println("===== ALUNOS =====");

                    for (int i = 0; i < alunos.size(); i++) {
                        System.out.println((i + 1) + " - " + alunos.get(i));
                    }

                    System.out.println("Escolha o aluno:");
                    int alunoEscolhido = sc.nextInt();
                    sc.nextLine();

                    alunoEscolhido--;

                    if (alunoEscolhido < 0 || alunoEscolhido >= alunos.size()) {
                        System.out.println("Aluno inválido!");
                        break;
                    }

                    String alunoAtual = alunos.get(alunoEscolhido);

                    System.out.println("""
            
            ===== DISCIPLINAS =====
            1 - Matemática Básica | 40 horas
            2 - Programação Java | 60 horas
            3 - Física Experimental | 50 horas
            4 - Inglês Intermediário | 45 horas
            5 - Robótica | 70 horas
            """);

                    System.out.println("Escolha a nova disciplina:");
                    int novaDisciplina = sc.nextInt();
                    sc.nextLine();

                    String nomeDisciplina = "";
                    int cargaHoraria = 0;

                    switch (novaDisciplina) {

                        case 1:
                            nomeDisciplina = "Matemática Básica";
                            cargaHoraria = 40;
                            break;

                        case 2:
                            nomeDisciplina = "Programação Java";
                            cargaHoraria = 60;
                            break;

                        case 3:
                            nomeDisciplina = "Física Experimental";
                            cargaHoraria = 50;
                            break;

                        case 4:
                            nomeDisciplina = "Inglês Intermediário";
                            cargaHoraria = 45;
                            break;

                        case 5:
                            nomeDisciplina = "Robótica";
                            cargaHoraria = 70;
                            break;

                        default:
                            System.out.println("Disciplina inválida!");
                            break;
                    }

                    if (alunoAtual.contains(nomeDisciplina)) {

                        System.out.println("Aluno já está matriculado nessa disciplina!");

                    } else {

                        alunoAtual = alunoAtual.replace(
                                " | Carga total:",
                                ", " + nomeDisciplina + " | Carga total:"
                        );

                        String[] partes = alunoAtual.split("Carga total: ");

                        int cargaAtual = Integer.parseInt(
                                partes[1].replace(" horas", "").trim()
                        );

                        int novaCarga = cargaAtual + cargaHoraria;

                        alunoAtual = partes[0] + "Carga total: " + novaCarga + " horas";

                        alunos.set(alunoEscolhido, alunoAtual);

                        System.out.println("Nova disciplina adicionada!");
                    }

                    break;
                case 5 :
                    System.out.println("Saindo");
                    break;
                default:
                    System.out.println("Opção invalida");
            }
        } while (opcaoAluno != 5);

        sc.close();
    }
        }