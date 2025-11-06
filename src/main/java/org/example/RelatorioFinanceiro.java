package org.example;

public class RelatorioFinanceiro {
    private String status;

    public RelatorioFinanceiro() {
        this.status = "Em elaboração";
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}