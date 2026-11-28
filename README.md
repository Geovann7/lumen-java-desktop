
<h1 align="center">Lúmen — Java Desktop</h1>

<p align="center">
  Sistema Integrado de Organização Pessoal
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/JavaFX-21.0.6-007396?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" />
  <img src="https://img.shields.io/badge/IntelliJ_IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white" />
  <img src="https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Projeto-Acadêmico-8B5CF6?style=flat-square" />
  <img src="https://img.shields.io/badge/PUCPR-Engenharia%20de%20Software-B91C1C?style=flat-square" />
  <img src="https://img.shields.io/badge/Semestre-2026.1-2563EB?style=flat-square" />
  <img src="https://img.shields.io/badge/Paradigma-POO-16A34A?style=flat-square" />
  <img src="https://img.shields.io/badge/Tipo-Desktop-EA580C?style=flat-square" />
</p>

---

## Sobre o projeto

O Lúmen Desktop é uma aplicação desenvolvida no terceiro
semestre do curso de Engenharia de Software da Pontifícia
Universidade Católica do Paraná (PUCPR), durante a
disciplina de Programação Orientada a Objetos.

O projeto surgiu da necessidade de centralizar diferentes
aspectos da organização pessoal em um único ambiente
digital, considerando que muitas pessoas utilizam
aplicativos separados para administrar suas metas,
finanças e registros cotidianos.

A solução reúne três módulos principais: gerenciamento
de metas pessoais, planejamento financeiro e diário
pessoal com registro de humor.

A aplicação foi desenvolvida em Java, utilizando JavaFX
para a construção das interfaces gráficas e serialização
de objetos para a persistência local das informações.

O projeto também está relacionado à proposta desenvolvida
na disciplina de Experiência Criativa: Projetando Soluções
Computacionais.

---

## Objetivos

- Desenvolver uma aplicação desktop utilizando Java.
- Aplicar conceitos de Programação Orientada a Objetos.
- Centralizar diferentes áreas da organização pessoal.
- Implementar interfaces gráficas com JavaFX.
- Trabalhar com classes, objetos e encapsulamento.
- Implementar operações de cadastro, consulta,
  atualização e exclusão de informações.
- Utilizar coleções de objetos.
- Implementar persistência de dados por serialização.
- Aplicar tratamento de exceções.
- Organizar o código por responsabilidades.
- Desenvolver uma solução de forma colaborativa.

---

## Funcionalidades

### Gerenciamento de metas pessoais

- Cadastro de metas.
- Definição de título e descrição.
- Definição de prazo.
- Registro do progresso.
- Visualização das metas cadastradas.
- Atualização de informações.
- Exclusão de metas.
- Gerenciamento de categorias.
- Definição de nome, descrição e cor das categorias.
- Persistência local das informações.

### Planejamento financeiro

- Cadastro de metas financeiras.
- Definição do nome da meta.
- Definição do valor financeiro desejado.
- Definição da data limite.
- Consulta das metas financeiras.
- Atualização dos registros.
- Exclusão de metas.
- Cadastro e gerenciamento de categorias financeiras.
- Armazenamento local dos registros.

### Diário pessoal

- Cadastro de entradas no diário.
- Registro de título e texto.
- Definição da data.
- Classificação por categorias.
- Consulta dos registros cadastrados.
- Edição das entradas.
- Exclusão de registros.
- Persistência das informações em arquivos.

### Registro de humor

- Cadastro do estado emocional.
- Seleção do humor.
- Registro da intensidade.
- Inclusão de observações.
- Definição da data do registro.
- Consulta dos registros anteriores.
- Atualização das informações.
- Exclusão de registros.
- Armazenamento local dos objetos.

---

##  Tecnologias utilizadas

| Tecnologia | Finalidade |
|------------|------------|
| Java 17 | Linguagem de programação |
| JavaFX 21.0.6 | Desenvolvimento da interface gráfica |
| Apache Maven | Gerenciamento de dependências e build |
| IntelliJ IDEA | Ambiente de desenvolvimento |
| Java Collections | Gerenciamento de coleções de objetos |
| Java I/O | Manipulação de arquivos |
| Serializable | Serialização de objetos |
| LocalDate | Manipulação de datas |
| Git e GitHub | Controle de versão |

O projeto também possui dependências do JUnit 5
configuradas no Maven para suporte a testes.

---

## Conceitos de Programação Orientada a Objetos

### Encapsulamento

Utilização de atributos privados e métodos públicos
para acesso e alteração controlada das informações.

### Classes e objetos

Representação das entidades do sistema por meio de
classes, como Meta, Categoria, EntradaDiario,
RegistroHumor e MetaFinanceira.

### Abstração

Representação das características relevantes de
cada entidade, de acordo com suas responsabilidades.

### Herança

Utilização da classe Application do JavaFX como
base para as classes responsáveis pela inicialização
das aplicações gráficas.

### Interfaces

Implementação da interface Serializable para
possibilitar a persistência dos objetos.

### Coleções de objetos

Utilização de ArrayList para armazenar e manipular
conjuntos de objetos durante a execução.

### Tratamento de exceções

Utilização de estruturas try-catch para tratar
erros relacionados à manipulação de arquivos,
conversão de dados e recuperação de informações.

---

## Operações CRUD

Os módulos implementam operações de gerenciamento
de informações, contemplando os conceitos de CRUD.

| Operação | Descrição |
|----------|-----------|
| Create | Cadastro de novos registros |
| Read | Consulta e listagem dos registros |
| Update | Atualização de informações |
| Delete | Exclusão dos registros |

---

## Arquitetura da aplicação

O projeto utiliza uma organização modular, com
separação de responsabilidades entre classes de
modelo, interface gráfica e persistência.

- **Model:** representação dos dados e entidades.
- **View:** construção das interfaces gráficas.
- **Repository:** gerenciamento da persistência dos objetos.
- **Util:** métodos auxiliares e componentes reutilizáveis.
- **App:** inicialização e navegação da aplicação.

Nos módulos de diário e metas, essas responsabilidades
são organizadas em pacotes específicos.

No módulo financeiro, as operações de persistência
também são implementadas nas classes de modelo.

```text
HomeApp
   |
   +-- Metas pessoais
   |     +-- Metas
   |     +-- Categorias
   |
   +-- Planejamento financeiro
   |     +-- Metas financeiras
   |     +-- Categorias financeiras
   |
   +-- Diário pessoal
         +-- Entradas do diário
         +-- Registros de humor
```

---

## Estrutura do projeto

```text
ProjetoIntegrador/
|
+-- .mvn/
|   +-- wrapper/
|
+-- src/
|   +-- main/
|       +-- java/
|       |   +-- module-info.java
|       |   +-- com/example/projetointegrador/
|       |       |
|       |       +-- HomeApp.java
|       |       |
|       |       +-- diario/
|       |       |   +-- app/
|       |       |   +-- model/
|       |       |   +-- repository/
|       |       |   +-- util/
|       |       |   +-- view/
|       |       |
|       |       +-- financeiro/
|       |       |   +-- Categoria.java
|       |       |   +-- MetaFinanceira.java
|       |       |   +-- Main.java
|       |       |   +-- TelaCategoria.java
|       |       |   +-- TelaMetaFinanceira.java
|       |       |   +-- TelaMenuFinanceiro.java
|       |       |
|       |       +-- Metas/
|       |           +-- app/
|       |           +-- model/
|       |           +-- repository/
|       |           +-- Util/
|       |           +-- view/
|       |
|       +-- resources/
|
+-- pom.xml
+-- mvnw
+-- mvnw.cmd
+-- .gitignore
+-- README.md
```

---

## Persistência de dados

Diferentemente de aplicações que utilizam bancos
de dados relacionais, o Lúmen Desktop utiliza
serialização de objetos para armazenar informações
localmente.

A persistência é realizada por meio das classes:

- ObjectOutputStream
- ObjectInputStream
- FileOutputStream
- FileInputStream
- File
- Serializable

### Arquivos de armazenamento

| Arquivo | Finalidade |
|---------|-----------|
| dados/entradas.dat | Entradas do diário pessoal |
| dados/humores.dat | Registros de humor |
| metas.dat | Metas pessoais |
| categoriasRepository.dat | Categorias de metas pessoais |
| categorias.dat | Categorias financeiras |
| ArquivoFinanceiro.dat | Metas financeiras |

Os arquivos são utilizados para recuperar os dados
entre diferentes execuções da aplicação.

Por questões de privacidade, os arquivos de dados
gerados durante a utilização do sistema não devem
ser publicados no repositório.

---

## Como executar o projeto

### Pré-requisitos

- JDK 17 ou versão compatível.
- IntelliJ IDEA.
- Maven ou Maven Wrapper.
- Conexão com a internet para o primeiro
  download das dependências.

### 1. Obtenha o projeto

Baixe ou clone este repositório pelo GitHub.

### 2. Abra o projeto no IntelliJ IDEA

1. Abra o IntelliJ IDEA.
2. Clique em Open.
3. Selecione a pasta principal do projeto.
4. Importe o projeto Maven.
5. Configure o Project SDK para Java 17.
6. Aguarde o carregamento das dependências.

### 3. Execute a aplicação

No terminal do IntelliJ IDEA, execute:

#### Windows

```powershell
.\mvnw.cmd clean javafx:run
```

#### Linux ou macOS

```bash
./mvnw clean javafx:run
```

Caso possua o Maven instalado globalmente:

```bash
mvn clean javafx:run
```

A classe principal configurada no Maven é:

```text
com.example.projetointegrador.HomeApp
```

A aplicação abrirá uma interface gráfica contendo
os três módulos principais do sistema.

Não é necessário instalar XAMPP, MySQL ou utilizar
um navegador para executar a aplicação.

---

##  Minha contribuição no projeto

Durante o desenvolvimento em equipe, minha
responsabilidade esteve concentrada no módulo
de diário pessoal e registro de humor.

Entre as atividades desenvolvidas estão:

- Implementação da classe de inicialização do módulo.
- Desenvolvimento das classes de modelo.
- Construção das interfaces gráficas com JavaFX.
- Implementação das funcionalidades do diário pessoal.
- Desenvolvimento do registro de humor.
- Implementação de operações CRUD.
- Persistência de objetos por serialização.
- Manipulação de arquivos.
- Validação de informações.
- Organização de classes e responsabilidades.

### Principais classes sob minha responsabilidade

| Classe | Responsabilidade |
|--------|------------------|
| MainApp | Inicialização do módulo diário |
| EntradaDiario | Representação das entradas do diário |
| RegistroHumor | Representação dos registros de humor |
| EntradaDiarioRepository | Persistência das entradas |
| RegistroHumorRepository | Persistência dos registros de humor |
| TelaMenu | Navegação do módulo |
| TelaEntradaDiario | Interface do diário pessoal |
| TelaRegistroHumor | Interface de registro de humor |
| AlertaUtil | Exibição de mensagens e alertas |
| DataUtil | Operações auxiliares relacionadas a datas |

Essa experiência possibilitou aprofundar os
conhecimentos em Programação Orientada a Objetos,
desenvolvimento de interfaces gráficas e
persistência de informações.

---

## Aprendizados adquiridos

- Desenvolvimento de aplicações desktop em Java.
- Programação Orientada a Objetos.
- Encapsulamento e abstração.
- Instanciação e interação entre objetos.
- Herança e implementação de interfaces.
- Manipulação de coleções.
- Desenvolvimento de interfaces com JavaFX.
- Tratamento de eventos.
- Manipulação e armazenamento de arquivos.
- Serialização e desserialização de objetos.
- Tratamento de exceções.
- Organização modular de código.
- Gerenciamento de dependências com Maven.
- Desenvolvimento colaborativo de software.

---

## Contexto acadêmico

| Informação | Descrição |
|------------|-----------|
| Instituição | Pontifícia Universidade Católica do Paraná |
| Escola | Escola Politécnica |
| Curso | Engenharia de Software |
| Disciplina | Programação Orientada a Objetos |
| Período | 3º semestre |
| Ano letivo | 2026/1 |
| Professor | Abimael Alves de Oliveira Junior |
| Equipe | 14 |
| IDE | IntelliJ IDEA |

### Resultados de aprendizagem

**RA1 — Classes, objetos e encapsulamento**

Desenvolvimento de programas baseados na interação
entre objetos e na organização de suas responsabilidades.

**RA2 — Hierarquia de classes**

Desenvolvimento de programas utilizando hierarquia
de classes, herança, interfaces e tratamento de exceções.

**RA3 — Entrada, saída e persistência de dados**

Desenvolvimento de programas que realizam operações
de entrada e saída de dados, manipulação de arquivos
e persistência de objetos por serialização.

O projeto foi desenvolvido como parte da avaliação
do RA3, integrando conhecimentos abordados durante
a disciplina.

Projeto desenvolvido de forma colaborativa como
atividade acadêmica da PUCPR.

---

## Projeto relacionado

Este projeto está relacionado à aplicação web Lúmen,
desenvolvida durante a disciplina de Experiência
Criativa: Projetando Soluções Computacionais.

[Conheça o Projeto Lúmen Web](https://github.com/Geovann7/Projeto-Lumen)

---

<p align="center">
  Organizando o presente e construindo novas conquistas.
</p>
