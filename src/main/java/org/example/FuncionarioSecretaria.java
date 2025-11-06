package org.example;

public class FuncionarioSecretaria extends Funcionario {
    @Override
    public boolean processar(RelatorioFinanceiro relatorio) {
        if ("Em elaboração".equals(relatorio.getStatus())) {
            relatorio.setStatus("Revisado pela Secretaria");
            return true;
        } else if (proximo != null) {
            return proximo.processar(relatorio);
        }
        return false;
    }
}
