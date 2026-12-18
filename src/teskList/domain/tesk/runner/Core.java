package teskList.domain.tesk.runner;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Core {
    private static final Scanner scanner = new Scanner(System.in);

    public Map<Integer, Tarefa> mapaTarefas = new HashMap<>();
    public int proximoId = 1;

    public void criarTarefa(String titulo, String descricao, LocalDateTime data, Prioridade prioridade) {
        if (titulo == null || titulo.isBlank() || descricao == null || descricao.isBlank()) {
            System.out.println("Título ou tarefa inválida.");
            return;
        }
        if (data == null) {
            System.out.println("Data inválida.");
            return;
        }
        if (prioridade == null) {
            System.out.println("Prioridade inválida.");
            return;
        }

        Tarefa tarefa = new Tarefa(titulo.trim(), proximoId, prioridade, data, descricao.trim());
        mapaTarefas.put(proximoId, tarefa);
        System.out.println("Tarefa criada com sucesso!");
        proximoId++;
    }

    public static int lerInt() {
        while (true) {
            String entrada = scanner.nextLine().trim();

            if (entrada.isBlank()) {
                System.out.println("Você não digitou nada, tente novamente:");
                continue;
            }

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite apenas números inteiros, tente novamente:");
            }
        }
    }

    public static LocalDateTime lerDataHora() {
        DateTimeFormatter formatoDataHora = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm")
                .withResolverStyle(java.time.format.ResolverStyle.STRICT);
        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(java.time.format.ResolverStyle.STRICT);
        while (true) {
            System.out.println("Digite a data/hora (ex: 10/12 14:00, 10/12/2027 14:00, 10/12 ou 10/12/2027):");
            String entrada = scanner.nextLine().trim();

            if (entrada.isBlank()) {
                System.out.println("Você não digitou nada! Tente novamente.");
                continue;
            }

            LocalDateTime agora = LocalDateTime.now();
            LocalDateTime resultado = null;

            try {
                if (entrada.matches("\\d{2}/\\d{2}/\\d{4} \\d{2}:\\d{2}")) {
                    resultado = LocalDateTime.parse(entrada, formatoDataHora);
                } else if (entrada.matches("\\d{2}/\\d{2} \\d{2}:\\d{2}")) {
                    String[] partes = entrada.split(" ");
                    String comAno = partes[0] + "/" + agora.getYear() + " " + partes[1];
                    resultado = LocalDateTime.parse(comAno, formatoDataHora);
                } else if (entrada.matches("\\d{2}/\\d{2}/\\d{4}")) {
                    resultado = LocalDate.parse(entrada, formatoData).atTime(13, 0);
                } else if (entrada.matches("\\d{2}/\\d{2}")) {
                    String comAno = entrada + "/" + agora.getYear();
                    resultado = LocalDate.parse(comAno, formatoData).atTime(13, 0);
                }

                if (resultado.isBefore(agora)) {
                    System.out.println("Essa data/hora está no passado! Tente novamente.");
                    continue;
                }

                return resultado;

            } catch (DateTimeParseException e) {
                System.out.println("Data ou hora inválida! Tente novamente.");
            }
        }
    }

    public void gerenciar() {
        System.out.println("CRIANDO TAREFA");
        System.out.println("-".repeat(10));

        System.out.println("Digite o título da tarefa:");
        String titulo = scanner.nextLine();

        System.out.println("Digite a tarefa:");
        String descricao = scanner.nextLine();

        Prioridade prioridade = null;
        while (prioridade == null) {
            System.out.println("Qual o nível de prioridade da tarefa (1-Baixa, 2-Média, 3-Alta):");
            try {
                prioridade = Prioridade.deValor(lerInt());
            } catch (IllegalArgumentException e) {
                System.out.println("Prioridade inválida! Digite 1, 2 ou 3.");
            }
        }

        System.out.println("Qual a data da tarefa:");
        LocalDateTime data = lerDataHora();

        criarTarefa(titulo, descricao, data, prioridade);
    }

    public void printMap() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (Tarefa tarefa : mapaTarefas.values()) {
            System.out.println("Título: " + tarefa.getTitulo());
            System.out.println("Tarefa: " + tarefa.getTarefa());
            System.out.println("ID: " + tarefa.getID());
            System.out.println("Prioridade: " + tarefa.getPrioriade());
            System.out.println("Status da tarefa: " + tarefa.getStatus());
            System.out.println("Data: " + tarefa.getData().format(formato));
            System.out.println("-".repeat(20));
        }
    }

    public void print(Tarefa tarefa){

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        System.out.println("Título: " + tarefa.getTitulo());
        System.out.println("Tarefa: " + tarefa.getTarefa());
        System.out.println("ID: " + tarefa.getID());
        System.out.println("Prioridade: " + tarefa.getPrioriade());
        System.out.println("Status da tarefa: " + tarefa.getStatus());
        System.out.println("Data: " + tarefa.getData().format(formato));
        System.out.println("-".repeat(20));
    }

    public Tarefa buscarTarefa() {
        System.out.println("\n---- BUSCA ----");
        System.out.println("Digite o título ou palavra-chave da tarefa que você deseja:");
        String busca = scanner.nextLine().trim();
        ArrayList <Tarefa> encontradas = new ArrayList<>();
        Tarefa tarefaEnco;
        if (busca.isEmpty()) {
            System.out.println("Você não digitou nada.");
            System.out.println("-------------------");
            return null;
        }

        Pattern pattern = Pattern.compile(Pattern.quote(busca), Pattern.CASE_INSENSITIVE);

        for (Tarefa tarefa : mapaTarefas.values()) {
            boolean achouTitulo = pattern.matcher(tarefa.getTitulo()).find();
            boolean achouDescricao = pattern.matcher(tarefa.getTarefa()).find();

            if (achouTitulo || achouDescricao) {
                System.out.println("Encontrado!");
                encontradas.add(tarefa);
            }
        }
        if(encontradas.isEmpty()) {
            System.out.println("Não encontrado.");
            System.out.println("-------------------");
            return null;
        }
        if(encontradas.size() == 1){
            for(Tarefa encon : encontradas){
                print(encon);
            }
            tarefaEnco = encontradas.get(0);
            return tarefaEnco;
        }
        System.out.println("Tarefas encontradas");
        for(Tarefa encon : encontradas){
            print(encon);
        }
        System.out.println("-------------------");
        System.out.println("digite o ID da tarefa que deseja:");
        int selecionaID = lerInt();
        tarefaEnco = mapaTarefas.get(selecionaID);

        if(tarefaEnco != null){
            System.out.println("tarefa selecionada");
            return tarefaEnco;
        }
        else {
            System.out.println("ID não encontrado");
            return null;
        }


    }

    public void alterarTarefas() {
        System.out.println("---- ALTERAR TAREFAS ----");
        System.out.println("Procure a tarefa que você quer alterar:");
        printMap();
        Tarefa tarefa = buscarTarefa();
        if (tarefa == null) {
            System.out.println("Tarefa não encontrada.");
            return;
        }

        System.out.println("Você quer alterar o (1) título, a (2) tarefa, a (3) data ou (4) status?");
        String opcao = scanner.nextLine().trim();

        switch (opcao) {
            case "1":
                System.out.println("Digite o novo título:");
                String titulo = scanner.nextLine();
                if (!titulo.trim().isBlank()) {
                    tarefa.setTitulo(titulo.trim());
                    System.out.println("Título atualizado com sucesso!");
                } else {
                    System.out.println("Não foi possível mudar o título.");
                }
                break;
            case "2":
                System.out.println("Digite a nova tarefa:");
                String descricao = scanner.nextLine();
                if (!descricao.trim().isBlank()) {
                    tarefa.setTarefa(descricao.trim());
                    System.out.println("Tarefa atualizada com sucesso!");
                } else {
                    System.out.println("Não foi possível mudar a tarefa.");
                }
                break;
            case "3":
                tarefa.setData(lerDataHora());
                System.out.println("Data atualizada com sucesso!");
                break;
            case "4":
                System.out.println("A tarefa está (1-para fazer, 2-sendo feita, 3-concluída):");
                try {
                    StatusTarefa novoStatus = StatusTarefa.setStatusTareafa(lerInt());
                    tarefa.setStatus(novoStatus);
                    System.out.println("Status alterado com sucesso!");
                } catch (IllegalArgumentException e) {
                    System.out.println("Opção de status inválida! Use 1, 2 ou 3.");
                }
                break;
            default:
                System.out.println("Essa opção é inválida.");
        }
    }

    public void excluirTarefa() {
        printMap();
        System.out.println("-------------------");
        System.out.println("Busque a tarefa que deseja excluir:");
        Tarefa tarefa = buscarTarefa();
        if (tarefa == null) {
            System.out.println("Essa tarefa não foi encontrada.");
            return;
        }
        int id = tarefa.getID();
        mapaTarefas.remove(id);
        System.out.println("Tarefa removida com sucesso!");
    }


}





