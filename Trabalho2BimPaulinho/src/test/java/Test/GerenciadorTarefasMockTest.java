package Test;

import com.mycompany.trabalho2bimpaulinho.GerenciadorDeTarefas;
import com.mycompany.trabalho2bimpaulinho.Prioridade;
import com.mycompany.trabalho2bimpaulinho.RepositorioTarefas;
import com.mycompany.trabalho2bimpaulinho.Tarefa;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class GerenciadorTarefasMockTest {
    private GerenciadorDeTarefas gerenciador;
    private RepositorioTarefas repositorioMock;

    @BeforeEach
    void setUp() {
        repositorioMock = mock(RepositorioTarefas.class);
        gerenciador = new GerenciadorDeTarefas(repositorioMock);
    }

    @Test
    void testRepositorioChamadoAoAdicionarTarefa() {
        when(repositorioMock.salvar(any(Tarefa.class))).thenReturn(
            new Tarefa(1, "Teste", "Desc", Prioridade.MEDIA)
        );
        
        gerenciador.adicionarTarefa("Teste", "Descrição", Prioridade.MEDIA);
        
        verify(repositorioMock, times(1)).salvar(any(Tarefa.class));
    }

    @Test
    void testRepositorioChamadoAoBuscarTodas() {
        gerenciador.listarTodasTarefas();
        verify(repositorioMock, times(1)).buscarTodas();
    }

    @Test
    void testRepositorioChamadoAoExcluir() {
        when(repositorioMock.excluir(anyInt())).thenReturn(true);
        
        gerenciador.excluirTarefa(1);
        verify(repositorioMock, times(1)).excluir(1);
    }

    @Test
    void testTratamentoDeExcecaoDoRepositorio() {
        when(repositorioMock.salvar(any(Tarefa.class))).thenThrow(new RuntimeException("Erro no banco"));
        
        Exception exception = assertThrows(RuntimeException.class, () -> {
            gerenciador.adicionarTarefa("Titulo", "Desc", Prioridade.ALTA);
        });
        
        assertEquals("Erro no banco", exception.getMessage());
    }
}