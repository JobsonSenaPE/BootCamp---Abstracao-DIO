package br.com.jobsonsena.bootcamp.dominio;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BootCampTest {

    @Test
    void periodoEhDe45DiasAPartirDoInicio() {
        BootCamp bootCamp = new BootCamp("BootCamp Java", "Trilha Java",
                LocalDate.of(2026, 1, 1));

        assertEquals(LocalDate.of(2026, 1, 1), bootCamp.getDataInicial());
        assertEquals(LocalDate.of(2026, 2, 15), bootCamp.getDataFinal());
    }

    @Test
    void conteudosFicamNaOrdemDaTrilhaSemDuplicar() {
        BootCamp bootCamp = new BootCamp("BootCamp Java", "Trilha Java");
        Curso java = new Curso("Curso Java", "Fundamentos", 8);
        Curso js = new Curso("Curso JavaScript", "Fundamentos", 8);

        assertTrue(bootCamp.adicionarConteudo(java));
        assertTrue(bootCamp.adicionarConteudo(js));
        assertFalse(bootCamp.adicionarConteudo(new Curso("Curso Java", "Repetido", 2)));

        assertEquals(List.of(java, js), List.copyOf(bootCamp.getConteudos()));
    }

    @Test
    void bootCampVazioNaoTemConteudosNemDevs() {
        BootCamp bootCamp = new BootCamp("BootCamp Java", "Trilha Java");

        assertTrue(bootCamp.getConteudos().isEmpty());
        assertTrue(bootCamp.getDevsInscritos().isEmpty());
    }

    @Test
    void listasExpostasSaoSomenteLeitura() {
        BootCamp bootCamp = new BootCamp("BootCamp Java", "Trilha Java");
        Curso java = new Curso("Curso Java", "Fundamentos", 8);

        assertThrows(UnsupportedOperationException.class,
                () -> bootCamp.getConteudos().add(java));
        assertThrows(UnsupportedOperationException.class,
                () -> bootCamp.getDevsInscritos().add(new Dev("Camila")));
    }

    @Test
    void bootCampExigeNomeEDescricao() {
        assertThrows(IllegalArgumentException.class,
                () -> new BootCamp("", "Trilha Java"));
        assertThrows(IllegalArgumentException.class,
                () -> new BootCamp("BootCamp Java", " "));
    }
}
