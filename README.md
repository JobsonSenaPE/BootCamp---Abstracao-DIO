# BootCamp POO Java

Estudo de **programação orientada a objetos em Java 17**: um bootcamp com
cursos e mentorias, devs que se inscrevem, progridem na trilha e acumulam XP.

É um projeto de fundamentos — pequeno de propósito, para mostrar modelagem de
domínio, abstração, herança e polimorfismo sem framework no meio.

## O problema

Modelar a participação de devs em um bootcamp:

- um bootcamp tem nome, descrição, período de 45 dias e uma trilha ordenada
  de conteúdos;
- cada conteúdo é um **curso** (com carga horária) ou uma **mentoria** (com
  data), e cada tipo concede um XP diferente ao ser concluído;
- o dev se inscreve, recebe os conteúdos na ordem da trilha e conclui um a
  um, sempre o próximo da fila;
- o XP total do dev é a soma do XP dos conteúdos concluídos.

## Classes

| Classe | Papel |
|---|---|
| `Conteudo` | Classe **abstrata**: título, descrição e o método abstrato `calcularXp()`. |
| `Curso` | Herda de `Conteudo`; XP = 10 × carga horária. |
| `Mentoria` | Herda de `Conteudo`; XP fixo de 30 (padrão + bônus). |
| `BootCamp` | Nome, descrição, datas (início + 45 dias), conteúdos e devs inscritos. |
| `Dev` | Inscrição, progressão na trilha e XP total. |
| `Main` | Demonstração executável do domínio. |

Pacote: `br.com.jobsonsena.bootcamp` (domínio em `.dominio`).

## Conceitos demonstrados

- **Abstração** — `Conteudo` define o contrato; ninguém instancia um
  "conteúdo genérico".
- **Herança** — `Curso` e `Mentoria` reaproveitam título/descrição e só
  acrescentam o que é deles (carga horária, data).
- **Polimorfismo** — `Dev.calcularTotalXp()` soma `calcularXp()` de cada
  concluído sem saber se é curso ou mentoria; quem decide a regra é o objeto.
- **Encapsulamento** — coleções internas ficam em `LinkedHashSet` privado e
  são expostas somente para leitura; a ordem da trilha é preservada e
  duplicados não entram.
- **Regras de domínio** — não dá para se inscrever em bootcamp sem conteúdos,
  nem progredir sem inscrição ou depois de concluir tudo; inscrição repetida
  não duplica conteúdos; conteúdo já concluído não volta para a fila ao se
  inscrever em outro bootcamp; título, descrição, nome e carga horária são
  validados na criação.
- **Datas** — `LocalDate` para o período do bootcamp e a data da mentoria.

## Como rodar

Pré-requisito: **JDK 17**. O projeto usa Maven Wrapper, então não precisa
instalar o Maven.

```bash
# testes
./mvnw test

# compilar e executar a demonstração
./mvnw compile
java -cp target/classes br.com.jobsonsena.bootcamp.Main
```

No Windows, troque `./mvnw` por `mvnw.cmd`. No Linux/macOS, se o `mvnw`
perder a permissão de execução ao ser baixado, rode `chmod +x mvnw` uma vez.

## Exemplo de saída

```
BootCamp Java Developer (3 conteúdos, 2 devs inscritos)
Camila
  Concluídos: [Curso Java, Curso JavaScript]
  Inscritos:  [Mentoria de Java]
  XP total:   160.0
João
  Concluídos: [Curso Java]
  Inscritos:  [Curso JavaScript, Mentoria de Java]
  XP total:   80.0
```

## Testes

JUnit 5, cobrindo XP de curso/mentoria, validações, período de 45 dias,
ordem e duplicidade de conteúdos, inscrição (incluindo repetida e em
bootcamp vazio), progressão na ordem, XP acumulado e os casos de erro ao
progredir sem inscrição ou após concluir tudo.

```bash
./mvnw test
```

A CI (`.github/workflows/ci.yml`) roda a mesma suíte no GitHub Actions a cada
push ou pull request para a branch `master`.

## Estrutura

```
src/main/java/br/com/jobsonsena/bootcamp/
├── Main.java
└── dominio/
    ├── Conteudo.java
    ├── Curso.java
    ├── Mentoria.java
    ├── BootCamp.java
    └── Dev.java
src/test/java/br/com/jobsonsena/bootcamp/dominio/
├── ConteudoTest.java
├── BootCampTest.java
└── DevTest.java
```
