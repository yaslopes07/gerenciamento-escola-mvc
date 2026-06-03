# Sistema de Gerenciamento Escolar - Arquitetura MVC 

Aplicação de console em Java estruturada sob o padrão de arquitetura **MVC (Model-View-Controller)**, desenvolvida para consolidação de conceitos de Programação Orientada a Objetos (POO).

## Padrões de Projeto & Conceitos Aplicados
- **Arquitetura MVC:** Separação clara de responsabilidades entre a camada de dados (`Model`), regras de negócio e persistência em memória (`Controller`) e interface de usuário via console (`View`).
- **Abstração e Herança:** Utilização de classe abstrata (`Pessoa`) como superclasse para reaproveitamento de código e conceitos de encapsulamento de atributos (`private` com getters).
- **Manipulação de Coleções:** Uso da API `java.util.List` e `ArrayList` para persistência de dados em tempo de execução.

## 📁 Estrutura de Pastas
- `📁 Model`: Classes de domínio da aplicação (`Pessoa`, `Aluno`, `Professor`).
- `📁 Controller`: Camada intermediária responsável pelas regras de cadastro e busca.
- `📁 View`: Telas de interação no console (`Sistema`, `AlunoView`) e gerenciamento de inputs (`InputHelper`).
