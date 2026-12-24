<p align="center">
  <img src="https://img.shields.io/badge/Java-25-orange?logo=java&logoColor=white" alt="Java 25"/>
  <img src="https://img.shields.io/badge/Maven-3.x-red?logo=apache-maven&logoColor=white" alt="Maven"/>
  <img src="https://img.shields.io/badge/Status-Concluído-brightgreen" alt="Status"/>
  <img src="https://img.shields.io/badge/License-MIT-blue" alt="License MIT"/>
  <img src="https://img.shields.io/badge/PRs-welcome-brightgreen" alt="PRs Welcome"/>
</p>

<h1 align="center">Todo List Java</h1>

<p align="center">
  <b>Gerenciador de tarefas em linha de comando (CLI) desenvolvido em Java puro, com arquitetura em camadas.</b>
</p>

---

## Sobre o projeto

O **Todo List Java** é uma aplicação de terminal para gerenciamento de tarefas. O objetivo e demonstrar boas praticas de orientacao a objetos, separacao de responsabilidades e camadas bem definidas (Model, Service e Menu/CLI).

Voce pode adicionar, listar, concluir e remover tarefas atraves de um menu interativo no console.

---

## Funcionalidades

| Funcionalidade | Descricao |
|----------------|-----------|
| Adicionar tarefa | Cadastra uma nova tarefa com nome e status inicial |
| Listar tarefas | Exibe todas as tarefas cadastradas |
| Concluir tarefa | Marca uma tarefa como concluida |
| Remover tarefa | Exclui uma tarefa da lista |
| Sair | Encerra a aplicacao com mensagem amigavel |

---

## Arquitetura

O projeto segue uma arquitetura simples em camadas:

```mermaid
graph TD
    Main[Main] --> Menu[Menu / CLI]
    Menu --> Service[TarefaService]
    Service --> Model[Tarefa]
    
    style Main fill:#e1f5fe,stroke:#01579b
    style Menu fill:#e1f5fe,stroke:#01579b
    style Service fill:#fff3e0,stroke:#e65100
    style Model fill:#f3e5f5,stroke:#4a148c
```

### Camadas

```
todo/
├── src/main/java/br/com/todolist/
│   ├── Main.java          # Ponto de entrada da aplicacao
│   ├── menu/
│   │   └── Menu.java      # Interface de linha de comando (CLI)
│   ├── model/
│   │   └── Tarefa.java    # Entidade de dominio (Model)
│   └── service/
│       └── TarefaService.java  # Regras de negocio (Service)
```

---

## Tecnologias

<table align="center">
  <tr>
    <td>Tecnologia</td>
    <td>Versao</td>
    <td>Uso</td>
  </tr>
  <tr>
    <td><b>Java</b></td>
    <td>25</td>
    <td>Linguagem de programacao</td>
  </tr>
  <tr>
    <td><b>Maven</b></td>
    <td>3.x</td>
    <td>Gerenciador de dependencias e build</td>
  </tr>
  <tr>
    <td><b>JUnit</b></td>
    <td>5.x</td>
    <td>Testes unitarios (opcional)</td>
  </tr>
</table>

---

## Pre-requisitos

Antes de comecar, certifique-se de ter instalado:

- [Java JDK 25+](https://www.oracle.com/java/technologies/downloads/)
- [Maven](https://maven.apache.org/) (opcional, para build automatizado)

---

## Instalacao

Clone o repositorio:

```bash
git clone https://github.com/seu-usuario/todo-java.git
cd todo-java
```

### Compilando com Maven

```bash
mvn clean package
```

### Compilando com javac (sem Maven)

```bash
javac -d out todo/src/main/java/br/com/todolist/*.java todo/src/main/java/br/com/todolist/**/*.java
```

---

## Como usar

### Executando com Maven

```bash
mvn exec:java -Dexec.mainClass="br.com.todolist.Main"
```

### Executando diretamente

```bash
java -cp out br.com.todolist.Main
```

### Exemplo de uso no terminal

```
===== TODO LIST =====
Aplicacao iniciada!

1 - Adicionar tarefas
2 - Listar tarefas
3 - Concluir tarefas
4 - Remover tarefas
0 - Sair

Escolha uma opcao: 1
Nome da tarefa: Estudar Java
Tarefa Estudar Java adicionada com sucesso!
```

---

## Estrutura de pastas

```
todo-java/
├── .gitignore
├── README.md
├── pom.xml
└── todo/
    ├── .gitignore
    ├── pom.xml
    └── src/
        └── main/
            └── java/
                └── br/
                    └── com/
                        └── todolist/
                            ├── Main.java
                            ├── menu/
                            │   └── Menu.java
                            ├── model/
                            │   └── Tarefa.java
                            └── service/
                                └── TarefaService.java
```

---

## Contribuicao

Contribuicoes sao sempre bem-vindas. Para contribuir:

1. Faca um fork do projeto
2. Crie uma branch com sua feature: `git checkout -b feature/minha-feature`
3. Commit suas mudancas: `git commit -m 'feat: adiciona minha feature'`
4. Push para a branch: `git push origin feature/minha-feature`
5. Abra um Pull Request

---

## Licenca

Este projeto esta sob a licenca MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---

## Autor

Desenvolvido por Matheus.

<p align="center">
  <b>Se este projeto te ajudou, deixe uma estrela.</b>
</p>