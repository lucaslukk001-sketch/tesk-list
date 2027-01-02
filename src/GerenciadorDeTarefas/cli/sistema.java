package GerenciadorDeTarefas.cli;

import GerenciadorDeTarefas.domain.Prioridade;
import GerenciadorDeTarefas.domain.Tarefa;
import GerenciadorDeTarefas.service.GerenciarTarefas;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class sistema {
    Scanner scanner = new Scanner(System.in);
    private GerenciarTarefas gerenciar;
    Prioridade p;
    int ID = 1;

    public void criarTarefa() {
        System.out.println("----Criar Tarefa----");

        System.out.println("Digite o titulo:");
        String titulo = scanner.nextLine();


        System.out.println("Digite a tarerfa:");
        String descrecao = scanner.nextLine();

        LocalDateTime data = lerDataHora();

        System.out.println("Digite o nivel de proridade da tarefa:");
        Prioridade prioridade = p.setPrioridadeEnum(lerInt());


        LocalDateTime dataCriacao = LocalDateTime.now();


        gerenciar.salvar(data, dataCriacao, prioridade, ID, descrecao, titulo);

        ID++;
    }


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


    public LocalDateTime lerDataHora() {
        DateTimeFormatter formatoDataHoraAno = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        DateTimeFormatter formatoDataHoraSemAno = DateTimeFormatter.ofPattern("dd/MM HH:mm yyyy");
        DateTimeFormatter formatoDataAno = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter formatoDataSemAno = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        while (true) {
            System.out.println("Digite a data/hora de entrega a tarefa(ex: 10/12 14:00, 10/12/2027 14:00, 10/12 ou 10/12/2027):");
            String entrada = scanner.nextLine().trim();
            if (entrada.isBlank()) {
                System.out.println("Você não digitou nada! Tente novamente.");
            } else {
                LocalDateTime agora = LocalDateTime.now();

                try {
                    LocalDateTime resultado;
                    if (entrada.matches("\\d{2}/\\d{2}/\\d{4} \\d{2}:\\d{2}")) {
                        resultado = LocalDateTime.parse(entrada, formatoDataHoraAno);
                    } else if (entrada.matches("\\d{2}/\\d{2} \\d{2}:\\d{2}")) {
                        resultado = LocalDateTime.parse(entrada + " " + agora.getYear(), formatoDataHoraSemAno);
                    } else if (entrada.matches("\\d{2}/\\d{2}/\\d{4}")) {
                        resultado = LocalDate.parse(entrada, formatoDataAno).atTime(13, 0);
                    } else {
                        if (!entrada.matches("\\d{2}/\\d{2}")) {
                            System.out.println("Formato inválido! Use dd/MM, dd/MM/yyyy, dd/MM HH:mm ou dd/MM/yyyy HH:mm.");
                            continue;
                        }

                        resultado = LocalDate.parse(entrada + "/" + agora.getYear(), formatoDataSemAno).atTime(13, 0);
                    }

                    if (!resultado.isBefore(agora)) {
                        return resultado;
                    }

                    System.out.println("Essa data/hora está no passado! Tente novamente.");
                } catch (DateTimeParseException var8) {
                    System.out.println("Data ou hora inválida! Tente novamente.");
                }
            }
        }
    }


}
