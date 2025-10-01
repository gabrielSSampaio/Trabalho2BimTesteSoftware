package com.mycompany.trabalho2bimpaulinho;

import java.util.List;

public interface RepositorioTarefas {
    Tarefa salvar(Tarefa tarefa);
    List<Tarefa> buscarTodas();
    Tarefa buscarPorId(Integer id);
    boolean excluir(Integer id);
    Tarefa atualizar(Tarefa tarefa);
}