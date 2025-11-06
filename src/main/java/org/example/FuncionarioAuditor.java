package org.example;

public class FuncionarioAuditor extends Funcionario {
    @Override
    public boolean processar(RelatorioFinanceiro relatorio) {
        if ("Revisado pela Secretaria".equals(relatorio.getStatus())) {
            relatorio.setStatus("Auditoria concluída");
            return true;
        } else if (proximo != null) {
            return proximo.processar(relatorio);
        }
        return false;
    }
}
