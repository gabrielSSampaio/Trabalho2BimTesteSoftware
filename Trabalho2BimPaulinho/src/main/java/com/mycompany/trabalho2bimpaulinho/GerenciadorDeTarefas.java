package com.mycompany.trabalho2bimpaulinho;

import java.util.List;

public class GerenciadorDeTarefas {
    private RepositorioTarefas repositorio;

    public GerenciadorDeTarefas(RepositorioTarefas repositorio) {
        this.repositorio = repositorio;
    }

    public Tarefa adicionarTarefa(String titulo, String descricao, Prioridade prioridade) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Mano, o título não pode ficar vazio!");
        }
        
        Tarefa novaTarefa = new Tarefa(null, titulo.trim(), descricao, prioridade);
        return repositorio.salvar(novaTarefa);
    }

    public List<Tarefa> listarTodasTarefas() {
        return repositorio.buscarTodas();
    }

    public boolean marcarComoConcluida(Integer id) {
        Tarefa tarefa = repositorio.buscarPorId(id);
        if (tarefa != null) {
            tarefa.setStatus(Status.CONCLUIDA);
            repositorio.atualizar(tarefa);
            return true;
        }
        return false;
    }

    public boolean excluirTarefa(Integer id) {
        return repositorio.excluir(id);
    }

    public Tarefa buscarTarefaPorId(Integer id) {
        return repositorio.buscarPorId(id);
    }
}