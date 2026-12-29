package br.com.jobsonsena.bootcamp;

import br.com.jobsonsena.bootcamp.dominio.BootCamp;
import br.com.jobsonsena.bootcamp.dominio.Conteudo;
import br.com.jobsonsena.bootcamp.dominio.Curso;
import br.com.jobsonsena.bootcamp.dominio.Dev;
import br.com.jobsonsena.bootcamp.dominio.Mentoria;

import java.time.LocalDate;
import java.util.Set;
import java.util.stream.Collectors;

/** Demonstração do domínio: monta um bootcamp e faz dois devs progredirem. */
public class Main {

    public static void main(String[] args) {
        BootCamp bootCamp = new BootCamp(
                "BootCamp Java Developer",
                "Trilha de Java com cursos e mentoria");
        bootCamp.adicionarConteudo(new Curso("Curso Java", "Fundamentos e POO em Java", 8));
        bootCamp.adicionarConteudo(new Curso("Curso JavaScript", "Fundamentos de JavaScript", 8));
        bootCamp.adicionarConteudo(new Mentoria(
                "Mentoria de Java", "Tira-dúvidas com especialista", LocalDate.now()));

        Dev camila = new Dev("Camila");
        camila.inscreverBootCamp(bootCamp);
        camila.progredir();
        camila.progredir();

        Dev joao = new Dev("João");
        joao.inscreverBootCamp(bootCamp);
        joao.progredir();

        System.out.println(bootCamp.getNome() + " (" + bootCamp.getConteudos().size()
                + " conteúdos, " + bootCamp.getDevsInscritos().size() + " devs inscritos)");
        imprimirProgresso(camila);
        imprimirProgresso(joao);
    }

    private static void imprimirProgresso(Dev dev) {
        System.out.println(dev.getNome());
        System.out.println("  Concluídos: " + titulos(dev.getConteudosConcluidos()));
        System.out.println("  Inscritos:  " + titulos(dev.getConteudosInscritos()));
        System.out.println("  XP total:   " + dev.calcularTotalXp());
    }

    private static String titulos(Set<Conteudo> conteudos) {
        return conteudos.stream()
                .map(Conteudo::getTitulo)
                .collect(Collectors.joining(", ", "[", "]"));
    }
}
