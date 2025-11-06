package org.example;

public class FuncionarioReitor extends Funcionario {
    @Override
    public boolean processar(RelatorioFinanceiro relatorio) {
        if ("Liberado pelo Diretor".equals(relatorio.getStatus())) {
            relatorio.setStatus("Aprovado pelo Reitor");
            return true;
        } else if (proximo != null) {
            return proximo.processar(relatorio);
        }
        return false;
    }
}
