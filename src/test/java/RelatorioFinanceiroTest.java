import org.example.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RelatorioFinanceiroTest {
    private RelatorioFinanceiro relatorio;
    private Funcionario secretaria;
    private Funcionario auditor;
    private Funcionario coordenador;
    private Funcionario diretor;
    private Funcionario reitor;

    @BeforeEach
    public void setup() {
        relatorio = new RelatorioFinanceiro();
        secretaria = new FuncionarioSecretaria();
        auditor = new FuncionarioAuditor();
        coordenador = new FuncionarioCoordenador();
        diretor = new FuncionarioDiretor();
        reitor = new FuncionarioReitor();
        secretaria.setProximo(auditor);
        auditor.setProximo(coordenador);
        coordenador.setProximo(diretor);
        diretor.setProximo(reitor);
    }

    // Método auxiliar para avançar ao status desejado
    private void avancarRelatorioAte(String statusDesejado) {
        while (!relatorio.getStatus().equals(statusDesejado)) {
            boolean processado = secretaria.processar(relatorio);
            if (!processado) {
                break;
            }
        }
    }

    @Test
    public void deveComecarEmElaboracao() {
        assertEquals("Em elaboração", relatorio.getStatus());
    }

    @Test
    public void deveRevisarPelaSecretaria() {
        avancarRelatorioAte("Revisado pela Secretaria");
        assertEquals("Revisado pela Secretaria", relatorio.getStatus());
    }

    @Test
    public void devePassarParaAuditoria() {
        avancarRelatorioAte("Auditoria concluída");
        assertEquals("Auditoria concluída", relatorio.getStatus());
    }

    @Test
    public void deveAprovarPeloCoordenador() {
        avancarRelatorioAte("Aprovado pelo Coordenador");
        assertEquals("Aprovado pelo Coordenador", relatorio.getStatus());
    }

    @Test
    public void deveLiberarPeloDiretor() {
        avancarRelatorioAte("Liberado pelo Diretor");
        assertEquals("Liberado pelo Diretor", relatorio.getStatus());
    }

    @Test
    public void deveAprovarPeloReitor() {
        avancarRelatorioAte("Aprovado pelo Reitor");
        assertEquals("Aprovado pelo Reitor", relatorio.getStatus());
    }

    @Test
    public void processoIndevidoNaoMudaStatus() {
        avancarRelatorioAte("Aprovado pelo Reitor");
        boolean processado = secretaria.processar(relatorio);
        assertFalse(processado);
        assertEquals("Aprovado pelo Reitor", relatorio.getStatus());
    }
}
