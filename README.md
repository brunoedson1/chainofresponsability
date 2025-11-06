# 🔗 Padrão Chain of Responsibility – Relatório Financeiro

Este projeto demonstra a aplicação do **padrão comportamental Chain of Responsibility (Cadeia de Responsabilidade)** em **Java**, aplicado ao contexto de **aprovação hierárquica de relatórios financeiros**.  
O objetivo é ilustrar como uma **requisição pode percorrer uma cadeia de objetos (handlers)**, onde **cada um decide se processa ou encaminha** a requisição para o próximo.

> 💡 Ideal para fluxos de **aprovação, validação ou autorização** que seguem uma **hierarquia organizacional**.

---

## 🧱 O que é o padrão Chain of Responsibility?

O **Chain of Responsibility** é um **padrão comportamental** que permite **encadear objetos processadores (handlers)** para tratar uma requisição de forma sequencial.  
Cada handler decide se:
- Processa a requisição, ou  
- Passa para o próximo da cadeia.

> 🔁 Isso promove **baixo acoplamento** entre quem envia e quem processa a requisição, tornando o sistema mais **flexível e extensível**.

---

## 💼 Cenário: Aprovação Hierárquica de Relatórios Financeiros

Neste projeto, o padrão é usado para simular o **fluxo de aprovação** de um relatório financeiro dentro de uma organização.  
Cada funcionário é um **handler**, e a requisição (relatório) percorre a cadeia até ser **aprovada** ou **rejeitada**.

Cada funcionário pode:
- ✅ **Aprovar** o relatório (e encerrar o fluxo), ou  
- 🔁 **Encaminhar** para o próximo na cadeia.
