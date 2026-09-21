# Sistema de Gestão Escolar – Raio de Sol

> EXA 863 - MI - Programação | UEFS

## Sumário

- [01 · Visão Geral](#01--visão-geral)
- [02 · Escopo do Sistema](#02--escopo-do-sistema)
- [03 · Arquitetura do Sistema](#03--arquitetura-do-sistema)
- [04 · Funcionalidades](#04--funcionalidades)
- [05 · Estrutura do Projeto](#05--estrutura-do-projeto)
- [06 · Padrões de Projeto](#06--padrões-de-projeto)
- [07 · Tecnologias Utilizadas](#07--tecnologias-utilizadas)
- [08 · Considerações Finais](#08--considerações-finais)


## 01 · Visão Geral

O **Sistema de Gestão Escolar Raio de Sol** é uma aplicação desenvolvida em Java voltada para o gerenciamento estruturado de informações escolares, incluindo alunos, responsáveis, professores e turmas.

O sistema foi projetado como um **ambiente modular de gestão de dados**, priorizando organização, separação de responsabilidades e facilidade de manutenção.


## 02 · Escopo do Sistema

O sistema contempla:

- Cadastro e gerenciamento de alunos
- Cadastro e gerenciamento de responsáveis
- Cadastro de professores e turmas
- Relacionamento entre entidades escolares
- Persistência local de dados



## 03 · Arquitetura do Sistema

A aplicação segue o padrão **Model-View-Controller (MVC)**:

- **Model** → Representação das entidades do sistema
- **View** → Interface JavaFX
- **Controller** → Coordenação das regras de interação
- **Service Layer** → Regras de negócio e validações
- **Repository** → Persistência de dados


## 06 · Padrões de Projeto

- **MVC** → separação de responsabilidades
- **Singleton** → instâncias globais controladas
- **Repository Pattern** → abstração da persistência
- **Template Method** → reutilização de fluxos de validação e operações



## 07 · Tecnologias Utilizadas

- Java SE
- JavaFX
- Gson (JSON)
- POO (Programação Orientada a Objetos)
- Estruturas de dados (HashMap)
- IntelliJ IDEA


## 08 · Considerações Finais

O projeto **Raio de Sol** demonstra a aplicação prática dos conceitos vistos na disciplina de Programação II, consolidando conhecimentos de orientação a objetos, arquitetura de software e desenvolvimento de aplicações desktop.



<p align="center">
Sistema de Gestão Escolar · Problem-Based Learning · Java + MVC
</p>
