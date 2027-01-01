package GerenciadorDeTarefas.cli;

import GerenciadorDeTarefas.domain.Tarefa;
import GerenciadorDeTarefas.service.GerenciarTarefas;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class sistema {
    Scanner scanner = new Scanner(System.in);
    private GerenciarTarefas gerenciar;

    public int lerInt() {


        while (true) {
            System.out.println("Digite:");
            String entrada = scanner.nextLine();


            try {
                int saida = Integer.parseInt(entrada);

                return saida;
            } catch (NumberFormatException e) {
                System.out.println("Numero passado invalido");

            }
        }
    }

    public Tarefa buscaPorIDeTitulo() {
        System.out.println("----Busca ID ou Titulo----");


        System.out.println("Deseja procurar por 1-Titulo 2-ID ");
        String opcao = scanner.nextLine();

        switch (opcao) {

            case "1":
                return buscaTitulo();

            case "2":
                return buscaID();


            default:
                System.out.println("Opção invalida tente novamente");
                return null;
        }


    }

    public void mostrarTarefa(Tarefa tarefa) {
        System.out.println("----Tarefa----");
        System.out.println("Titulo: " + tarefa.getTitulo());
        System.out.println("Tarefa: " + tarefa.getTarefa());
        System.out.println("Prioridade: " + tarefa.getPrioridade());
        System.out.println("Status: " + tarefa.getStatus());
        System.out.println("Data de entrega: " + tarefa.getData());
        System.out.println("ID: " + tarefa.getID());
        System.out.println("--------------------");

    }

    public Tarefa buscaTitulo() {

        System.out.println("----Busca Titulo----");
        System.out.println("    ");
        System.out.println("Buscar tarefa por titulo digite:");
        String buscaT = scanner.nextLine();
        System.out.println("    ");

        List<Tarefa> encontradas = gerenciar.buscarTitulo(buscaT);

        if (encontradas.isEmpty()) {
            System.out.println("Nenhuma tarefa encontrada");
            return null;
        }
        if (encontradas.size() == 1) {
            System.out.println("Tarefa encontrada");
            mostrarTarefa(encontradas.get(0));
            return encontradas.get(0);

        }


        for (Tarefa tarefa : encontradas) {
            mostrarTarefa(tarefa);
            System.out.println("   ");
        }
        while (true) {
            System.out.println("   ");
            System.out.println("Selecione o ID da tarefa desejada:");
            int ID = lerInt();
            for (Tarefa tarefa : encontradas) {
                if (tarefa.getID() == ID) {
                    System.out.println("Tarefa encontrada");
                    return tarefa;
                }
            }

            System.out.println("ID inválido!");

        }

    }

    public Tarefa buscaID() {

        System.out.println("---- Busca por ID ----");
        System.out.println("Digite o ID da tarefa:");

        int id = lerInt();

        Optional<Tarefa> resultado = gerenciar.buscarID(id);

        if (resultado.isEmpty()) {
            System.out.println("Nenhuma tarefa encontrada!");
            return null;
        }

        Tarefa tarefa = resultado.get();

        System.out.println("Tarefa encontrada");

        mostrarTarefa(tarefa);

        return tarefa;


    }


}
