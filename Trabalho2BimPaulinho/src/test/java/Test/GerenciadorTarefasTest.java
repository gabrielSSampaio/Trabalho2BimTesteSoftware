package Test;

import com.mycompany.trabalho2bimpaulinho.GerenciadorDeTarefas;
import com.mycompany.trabalho2bimpaulinho.Prioridade;
import com.mycompany.trabalho2bimpaulinho.RepositorioTarefasEmMemoria;
import com.mycompany.trabalho2bimpaulinho.Status;
import com.mycompany.trabalho2bimpaulinho.Tarefa;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class GerenciadorTarefasTest {
    private GerenciadorDeTarefas gerenciador;
    private RepositorioTarefasEmMemoria repositorio;

    @BeforeEach
    void setUp() {
        repositorio = new RepositorioTarefasEmMemoria();
        gerenciador = new GerenciadorDeTarefas(repositorio);
    }

    @Test
    void testAdicionarTarefaComDadosValidos() {
        Tarefa tarefa = gerenciador.adicionarTarefa("Estudar Java", "Fazer os testes unitários", Prioridade.ALTA);
        
        assertNotNull(tarefa);
        assertEquals("Estudar Java", tarefa.getTitulo());
        assertEquals(Prioridade.ALTA, tarefa.getPrioridade());
        assertEquals(Status.PENDENTE, tarefa.getStatus());
    }

    @Test
    void testNaoPermitirTituloVazio() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            gerenciador.adicionarTarefa("", "Descrição qualquer", Prioridade.MEDIA);
        });
        
        assertEquals("Mano, o título não pode ficar vazio!", exception.getMessage());
    }

    @Test
    void testMarcarTarefaComoConcluida() {
        Tarefa tarefa = gerenciador.adicionarTarefa("Tarefa teste", "Descrição", Prioridade.BAIXA);
        Integer id = tarefa.getId();
        
        boolean resultado = gerenciador.marcarComoConcluida(id);
        
        assertTrue(resultado);
        Tarefa tarefaAtualizada = gerenciador.buscarTarefaPorId(id);
        assertEquals(Status.CONCLUIDA, tarefaAtualizada.getStatus());
    }

    @Test
    void testExcluirTarefaExistente() {
        Tarefa tarefa = gerenciador.adicionarTarefa("Tarefa pra excluir", "Descrição", Prioridade.MEDIA);
        Integer id = tarefa.getId();
        
        boolean resultado = gerenciador.excluirTarefa(id);
        
        assertTrue(resultado);
        assertNull(gerenciador.buscarTarefaPorId(id));
    }

    @Test
    void testExcluirTarefaNaoExistente() {
        boolean resultado = gerenciador.excluirTarefa(999);
        assertFalse(resultado);
    }

    @Test
    void testListarTodasTarefas() {
        gerenciador.adicionarTarefa("Tarefa 1", "Desc 1", Prioridade.ALTA);
        gerenciador.adicionarTarefa("Tarefa 2", "Desc 2", Prioridade.BAIXA);
        
        var tarefas = gerenciador.listarTodasTarefas();
        assertEquals(2, tarefas.size());
    }
}