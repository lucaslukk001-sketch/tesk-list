package GerenciadorDeTarefas.service;

import GerenciadorDeTarefas.domain.Tarefa;
import GerenciadorDeTarefas.infrastructure.ArmazemTarefas;
import GerenciadorDeTarefas.repository.RepositorioTarefas;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GerenciarTarefas {

    private RepositorioTarefas repositorio;

    public List<Tarefa> buscarTitulo(String titulo){
        return repositorio.buscarTitulo(titulo);
    }

    public Integer lerInt(String entrada){
        try {
            int saida = Integer.parseInt(entrada);

            return saida;
        }catch (NumberFormatException e){
            return null;
        }
    }

    public Optional<Tarefa> buscarID(int ID){
        return buscarID(ID);
    }

}
