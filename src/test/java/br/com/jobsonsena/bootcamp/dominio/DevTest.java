package br.com.jobsonsena.bootcamp.dominio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DevTest {

    private BootCamp bootCamp;
    private Curso cursoJava;
    private Curso cursoJs;
    private Mentoria mentoria;

    @BeforeEach
    void montarBootCamp() {
        cursoJava = new Curso("Curso Java", "Fundamentos e POO", 8);
        cursoJs = new Curso("Curso JavaScript", "Fundamentos", 8);
        mentoria = new Mentoria("Mentoria de Java", "Tira-dúvidas", LocalDate.now());

        bootCamp = new BootCamp("BootCamp Java Developer", "Trilha Java");
        bootCamp.adicionarConteudo(cursoJava);
        bootCamp.adicionarConteudo(cursoJs);
        bootCamp.adicionarConteudo(mentoria);
    }

    @Test
    void inscricaoEntregaConteudosNaOrdemERegistraODev() {
        Dev camila = new Dev("Camila");

        assertTrue(camila.inscreverBootCamp(bootCamp));

        assertEquals(List.of(cursoJava, cursoJs, mentoria),
                List.copyOf(camila.getConteudosInscritos()));
        assertTrue(camila.getConteudosConcluidos().isEmpty());
        assertEquals(0d, camila.calcularTotalXp());
        assertTrue(bootCamp.getDevsInscritos().contains(camila));
    }

    @Test
    void inscricaoRepetidaNaoDuplicaConteudos() {
        Dev camila = new Dev("Camila");
        camila.inscreverBootCamp(bootCamp);

        assertFalse(camila.inscreverBootCamp(bootCamp));
        assertEquals(3, camila.getConteudosInscritos().size());
        assertEquals(1, bootCamp.getDevsInscritos().size());
    }

    @Test
    void naoInscreveEmBootCampSemConteudos() {
        BootCamp vazio = new BootCamp("BootCamp Vazio", "Sem trilha ainda");
        Dev camila = new Dev("Camila");

        assertThrows(IllegalStateException.class, () -> camila.inscreverBootCamp(vazio));
        assertTrue(camila.getConteudosInscritos().isEmpty());
    }

    @Test
    void progredirConcluiNaOrdemDaTrilhaESomaXp() {
        Dev camila = new Dev("Camila");
        camila.inscreverBootCamp(bootCamp);

        assertEquals(cursoJava, camila.progredir());
        assertEquals(80d, camila.calcularTotalXp());

        assertEquals(cursoJs, camila.progredir());
        assertEquals(mentoria, camila.progredir());
        assertEquals(190d, camila.calcularTotalXp());
        assertTrue(camila.getConteudosInscritos().isEmpty());
        assertEquals(List.of(cursoJava, cursoJs, mentoria),
                List.copyOf(camila.getConteudosConcluidos()));
    }

    @Test
    void naoProgrideSemInscricao() {
        Dev camila = new Dev("Camila");

        assertThrows(IllegalStateException.class, camila::progredir);
        assertEquals(0d, camila.calcularTotalXp());
    }

    @Test
    void naoProgrideDepoisDeConcluirTudo() {
        Dev camila = new Dev("Camila");
        camila.inscreverBootCamp(bootCamp);
        camila.progredir();
        camila.progredir();
        camila.progredir();

        assertThrows(IllegalStateException.class, camila::progredir);
    }

    @Test
    void conteudoJaConcluidoNaoVoltaAoSeInscreverEmOutroBootCamp() {
        Dev camila = new Dev("Camila");
        camila.inscreverBootCamp(bootCamp);
        camila.progredir();

        BootCamp outro = new BootCamp("BootCamp Web", "Trilha web");
        outro.adicionarConteudo(new Curso("Curso Java", "Mesmo curso", 8));
        outro.adicionarConteudo(new Curso("Curso HTML", "Fundamentos", 4));

        assertTrue(camila.inscreverBootCamp(outro));
        assertEquals(List.of(cursoJs, mentoria,
                        new Curso("Curso HTML", "Fundamentos", 4)),
                List.copyOf(camila.getConteudosInscritos()));
    }

    @Test
    void devExigeNome() {
        assertThrows(IllegalArgumentException.class, () -> new Dev(" "));
    }
}
