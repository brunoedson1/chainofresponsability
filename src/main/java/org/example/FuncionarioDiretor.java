package org.example;

public class FuncionarioDiretor extends Funcionario {
    @Override
    public boolean processar(RelatorioFinanceiro relatorio) {
        if ("Aprovado pelo Coordenador".equals(relatorio.getStatus())) {
            relatorio.setStatus("Liberado pelo Diretor");
            return true;
        } else if (proximo != null) {
            return proximo.processar(relatorio);
        }
        return false;
    }
}