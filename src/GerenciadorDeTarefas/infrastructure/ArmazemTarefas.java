package GerenciadorDeTarefas.infrastructure;

import GerenciadorDeTarefas.domain.Tarefa;
import GerenciadorDeTarefas.repository.RepositorioTarefas;
import org.jetbrains.annotations.Contract;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ArmazemTarefas implements RepositorioTarefas {

    HashMap<Integer, Tarefa> MapTarefas = new HashMap<>();


    @Contract
    public List<Tarefa> buscarTitulo(String busca) {

        ArrayList<Tarefa> encontradas = new ArrayList<>();

        Pattern pattern = Pattern.compile(busca, Pattern.CASE_INSENSITIVE);

        for (Tarefa tarefa : MapTarefas.values()) {

            Matcher matcher = pattern.matcher(tarefa.getTitulo());
            Matcher matcher2 = pattern.matcher(tarefa.getTarefa());

            if (matcher.find() || matcher2.find()) {

                encontradas.add(tarefa);

            }

        }
        if (encontradas.isEmpty()) {
            return null;
        }
        return encontradas;
    }

    @Contract
    public Optional<Tarefa> buscarID(int id) {
        return Optional.ofNullable(MapTarefas.get(id));
    }

    @Contract
    public void add(Tarefa tarefa) {
        MapTarefas.put(tarefa.getID(), tarefa);

    }


    @Contract
    public void excluir(int Id) {

        MapTarefas.remove(Id);

    }

    @Contract
    public void atualizar(Tarefa tarefa) {
    }


}
