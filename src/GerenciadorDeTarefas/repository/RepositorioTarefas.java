package GerenciadorDeTarefas.repository;

import GerenciadorDeTarefas.domain.Tarefa;

import java.util.List;
import java.util.Optional;

public interface RepositorioTarefas {



    List<Tarefa> buscarTitulo(String busca);

    Optional<Tarefa> buscarID(int id);

    void add(Tarefa tarefa);

    void excluir(int Id);

    void atualizar(Tarefa tarefa);






}
