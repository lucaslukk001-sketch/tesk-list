package GerenciadorDeTarefas.service;

import GerenciadorDeTarefas.domain.Prioridade;
import GerenciadorDeTarefas.domain.Status;
import GerenciadorDeTarefas.domain.Tarefa;
import GerenciadorDeTarefas.infrastructure.ArmazemTarefas;
import GerenciadorDeTarefas.repository.RepositorioTarefas;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GerenciarTarefas {

    private RepositorioTarefas repositorio;

    public List<Tarefa> buscarTitulo(String titulo) {
        return repositorio.buscarTitulo(titulo);
    }

    public Integer lerInt(String entrada) {
        try {
            int saida = Integer.parseInt(entrada);

            return saida;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public Optional<Tarefa> buscarID(int ID) {
        return buscarID(ID);
    }

    private void validarTarefa(
            String titulo,
            String descricao,
            LocalDateTime data,
            Prioridade prioridade) {

        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título obrigatório!");
        }

        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("Descrição obrigatória!");
        }

        if (data == null) {
            throw new IllegalArgumentException("Data obrigatória!");
        }

        if (prioridade == null) {
            throw new IllegalArgumentException("Prioridade obrigatória!");
        }
    }

    public void salvar(LocalDateTime data, LocalDateTime dataCriacao, Prioridade prioridade, int ID, String descricao, String titulo) {


        validarTarefa(titulo, descricao, data, prioridade);


        Tarefa tarefa = new Tarefa(data, dataCriacao, prioridade, ID, descricao, titulo);

        repositorio.add(tarefa);

    }


}
