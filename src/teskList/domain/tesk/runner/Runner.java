package teskList.domain.tesk.runner;
import java.util.Scanner;
public class Runner {

    public static void main(String[] args) {

        Core core = new Core();
      Scanner scanner = new Scanner(System.in);

      boolean continuar = true;

      while(continuar){
          System.out.println("---- MENU ----");

          System.out.println("1-Adicionar tarefa");
          System.out.println("2-Ver tareafas");
          System.out.println("3-Buscar tarefas");
          System.out.println("4-Alterar tarefas");
          System.out.println("5-Excluir tarefa");
          System.out.println("6-Sair");
          String opcoes = scanner.nextLine();

          switch (opcoes){
              case "1":
                  core.gerenciar();
                  break;
              case "2":
                  core.printMap();
                  break;
              case "3":
                  core.buscarTarefa();
                  break;
              case "4":
                  core.alterarTarefas();
                  break;
              case "5":
                  core.excluirTarefa();
                  break;
              case "6":continuar = false;
              break;
              default:
                  System.out.println("Opção invalida");
                  break;

          }
      }
    }
}
