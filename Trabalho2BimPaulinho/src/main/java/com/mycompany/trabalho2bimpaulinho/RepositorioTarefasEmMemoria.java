package com.mycompany.trabalho2bimpaulinho;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class RepositorioTarefasEmMemoria implements RepositorioTarefas {
    private List<Tarefa> tarefas = new ArrayList<>();
    private AtomicInteger contadorId = new AtomicInteger(1);

    @Override
    public Tarefa salvar(Tarefa tarefa) {
        if (tarefa.getId() == null) {
            tarefa.setId(contadorId.getAndIncrement());
        } else {
            excluir(tarefa.getId());
        }
        tarefas.add(tarefa);
        return tarefa;
    }

    @Override
    public List<Tarefa> buscarTodas() {
        return new ArrayList<>(tarefas);
    }

    @Override
    public Tarefa buscarPorId(Integer id) {
        return tarefas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean excluir(Integer id) {
        return tarefas.removeIf(t -> t.getId().equals(id));
    }

    @Override
    public Tarefa atualizar(Tarefa tarefa) {
        return salvar(tarefa);
    }
}