import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        boolean executando = true;

        System.out.println("ToDo List");

        while (executando) {

            System.out.println("======Menu======");
            System.out.println("1- Cadastrar tarefas");
            System.out.println("2- Listar tarefas pendentes");
            System.out.println("3- Buscar tarefas por título");
            System.out.println("4- Marcar tarefas como concluída");
            System.out.println("5- Remover uma tarefa");
            System.out.println("0- Sair");

            System.out.println("Escolha uma opção: ");
            Scanner sc = new Scanner(System.in);
            int opcao = sc.nextInt();

            System.out.println("A opção escolhida foi " + opcao);

            executando = switch (opcao) {
                case 1 -> {
                    System.out.println("Cadastrar tarefas");
                    yield true;
                }
                case 2 -> {
                    System.out.println("Listar tarefas pendentes");
                    yield true;
                }
                case 3 -> {
                    System.out.println("Buscar tarefa por título");
                    yield true;
                }
                case 4 -> {
                    System.out.println("Marcar tarefa como concluída");
                    yield true;
                }
                case 5 -> {
                    System.out.println("Remover uma tarefa");
                    yield true;
                }
                case 0 -> {
                    System.out.println("Sair");
                    yield false;
                }
                default -> {
                    System.out.println("Opção inválida");
                    yield true;
                }
            };
        }
    }

}
