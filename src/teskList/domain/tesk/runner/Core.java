package teskList.domain.tesk.runner;

import jdk.swing.interop.SwingInterOpUtils;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Core {
    private static final Scanner scanner = new Scanner(System.in);

    public Map<Integer, Tesk> teskMap = new HashMap<>();
    public int ID = 1;


    public void createTesk(String tile, String tesk, LocalDateTime date, priority priority ) {
        if (tile.trim().toLowerCase().isBlank() || tesk.trim().toLowerCase().isBlank()) {
            System.out.println("titulo or tarefa invalida");
            return;
        }
        if (date == null) {
            System.out.println("data invalida");
            return;
        }
        if (priority == null) {
            System.out.println("prioridade invalida");
            return;
        }


        Tesk terefa = new Tesk(tile, ID, priority, date,tesk);
        teskMap.put(ID, terefa);
        System.out.println("tarefa criada com sucesso!!!");
        ID++;


    }

    public static int lerInt() {

        while (true) {

            String Entrada = scanner.nextLine();

            if (Entrada.trim().isBlank()) {
                System.out.println("Você não digitou nada, tente novamente:");
                continue;
            }


            try {
                return Integer.parseInt(Entrada);


            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida! Digite apenas números inteiros tente novamente:");
                continue;


            }
        }

    }

    public static LocalDateTime lerDataHora() {


        int dia, mes, ano, hora, minuto;

        LocalDateTime agora = LocalDateTime.now();


        while (true) {


            while (true) {
                System.out.println("Digite o dia(ex: 10):");
                dia = lerInt();
                System.out.println("Digite o mes(ex: 12):");
                mes = lerInt();
                System.out.println("Digite o ano(ex: 2026):");
                ano = lerInt();

                try {

                    LocalDate.of(ano, mes, dia);
                    break;
                } catch (Exception e) {
                    System.out.println("❌ Data inválida! Esse dia não existe neste mês/ano. Tente novamente.\n");
                }
            }


            while (true) {
                System.out.println("Digite o hora(0 a 23):");
                hora = lerInt();
                if (hora >= 0 && hora <= 23) {
                    break;
                }
                System.out.println("❌ Hora inválida! Digite um valor entre 0 e 23.");
            }


            while (true) {
                System.out.println("Digite o minuto(0 a 59):");
                minuto = lerInt();
                if (minuto >= 0 && minuto <= 59) {
                    break;
                }
                System.out.println("❌ Minuto inválido! Digite um valor entre 0 e 59.");
            }

            LocalDateTime datadataDigitada = LocalDateTime.of(ano, mes, dia, hora, minuto);

            if (datadataDigitada.isBefore(agora)) {
                System.out.println("Esta data esta no passado! Tente novamente");
                continue;
            }
            return LocalDateTime.of(ano, mes, dia, hora, minuto);


        }
    }


    public void gerenciar() {

        System.out.println("CRIANDO TAREFA");
        System.out.println("-".repeat(10));

        System.out.println("digite o titulo da tarefa:");
        String titulo = scanner.nextLine();

        System.out.println("digite a tarefa:");
        String tarefa = scanner.nextLine();

        System.out.println("Qual o nivel de prioridade da tarefa (1-Baixo, 2-Medio, 3-Alto padrão-1):");
        priority prioridade = priority.deValor(lerInt());

        System.out.println("Qual a data da tarefa:");
        LocalDateTime data = lerDataHora();

        createTesk(titulo, tarefa, data, prioridade);

    }

    public void print() {

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        for (Tesk terefa : teskMap.values()) {

            System.out.println("Titulo :" + terefa.getTitulo());
            System.out.println("Tarefa :" + terefa.getTarefa());
            System.out.println("Prioridade :" + terefa.getPrioriade());
            System.out.println("Data :" + terefa.getData().format(formato));
        }


    }


    public Tesk searchTesk() {

        System.out.println("\n---- BUSCA ----");
        System.out.println("Digite a tarefa por título que você quer buscar:");
        String busca = scanner.nextLine().trim();

        if (busca.isEmpty()) {
            System.out.println("Você não digitou nada.");
            System.out.println("-------------------");
            return null;
        }

        Pattern pattern = Pattern.compile(Pattern.quote(busca), Pattern.CASE_INSENSITIVE);

        for (Tesk tarefa : teskMap.values()) {
            boolean achouTitulo = pattern.matcher(tarefa.getTitulo()).find();
            boolean achouDescricao = pattern.matcher(tarefa.getTarefa()).find();

            if (achouTitulo || achouDescricao) {
                System.out.println("Encontrado!");
                System.out.println("Título: " + tarefa.getTitulo() + " | Tarefa: " + tarefa.getTarefa());
                System.out.println("-------------------");
                return tarefa; // Devolve o objeto Tesk encontrado
            }
        }

        System.out.println("Não encontrado.");
        System.out.println("-------------------");
        return null;
    }

    public void alterarTarefas() {


        System.out.println("---- ALTERAR TAREFAS ----");
        System.out.println("procure a tarefas que vocẽ quer alterar ");
        print();
        Tesk tarefa = searchTesk();
        if (tarefa == null) {
            System.out.println("a tarefa esta vazia");

            return;
        }
        System.out.println("Você quer alterar o (1)titulo, a (2)tarefa, a (3)data ou (4)a fazer");
        String opcao = scanner.nextLine();

        switch (opcao) {
            case "1":
                System.out.println("digite o novo titulo");
                String titulo = scanner.nextLine();
                if (titulo.trim().isEmpty()) {
                    tarefa.setTitulo(titulo);
                    System.out.println("Titulo atualizado com sucesso");
                } else {
                    System.out.println("não foi possivel mudar o titulo");

                }
                break;
            case "2":
                System.out.println("digite a novo tarefa");
                String descrecaao = scanner.nextLine();
                if (descrecaao.trim().isEmpty()) {
                    tarefa.setTarefa(descrecaao);
                    System.out.println("Tarefa atualizada com sucesso");
                } else {
                    System.out.println("não foi possivel mudar a tarefa");

                }
                break;
            case "3":
                tarefa.setData(lerDataHora());
                System.out.println("Data atualizada com sucesso");
                break;

            case "4":
                System.out.println("A tarefa esta (1-para fazer 2-sendo feita 3-concluida");
                break;

            default:
                System.out.println("Essa opção é invalida");
        }

    }
    public void fazer(){
        System.out.println("A tarefa esta (1-para fazer 2-sendo feita 3-concluida");

    }


}









