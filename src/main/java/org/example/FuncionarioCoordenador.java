package org.example;

public class FuncionarioCoordenador extends Funcionario {
    @Override
    public boolean processar(RelatorioFinanceiro relatorio) {
        if ("Auditoria concluída".equals(relatorio.getStatus())) {
            relatorio.setStatus("Aprovado pelo Coordenador");
            return true;
        } else if (proximo != null) {
            return proximo.processar(relatorio);
        }
        return false;
    }
}