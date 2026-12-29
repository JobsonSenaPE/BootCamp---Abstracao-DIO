package br.com.jobsonsena.bootcamp.dominio;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConteudoTest {

    @Test
    void xpDoCursoCresceComACargaHoraria() {
        assertEquals(80d, new Curso("Curso Java", "Fundamentos", 8).calcularXp());
        assertEquals(10d, new Curso("Curso curto", "Fundamentos", 1).calcularXp());
    }

    @Test
    void xpDaMentoriaEhFixoComBonus() {
        Mentoria mentoria = new Mentoria("Mentoria de Java", "Tira-dúvidas", LocalDate.now());
        assertEquals(30d, mentoria.calcularXp());
    }

    @Test
    void cursoExigeCargaHorariaPositiva() {
        assertThrows(IllegalArgumentException.class,
                () -> new Curso("Curso Java", "Fundamentos", 0));
        assertThrows(IllegalArgumentException.class,
                () -> new Curso("Curso Java", "Fundamentos", -4));
    }

    @Test
    void conteudoExigeTituloEDescricao() {
        assertThrows(IllegalArgumentException.class,
                () -> new Curso(" ", "Fundamentos", 8));
        assertThrows(IllegalArgumentException.class,
                () -> new Curso("Curso Java", null, 8));
    }

    @Test
    void mentoriaExigeData() {
        assertThrows(NullPointerException.class,
                () -> new Mentoria("Mentoria de Java", "Tira-dúvidas", null));
    }

    @Test
    void mesmoTipoETituloEhOMesmoConteudo() {
        Curso um = new Curso("Curso Java", "Fundamentos", 8);
        Curso outro = new Curso("curso java", "Outra descrição", 4);
        Mentoria mentoria = new Mentoria("Curso Java", "Tira-dúvidas", LocalDate.now());

        assertEquals(um, outro);
        assertEquals(um.hashCode(), outro.hashCode());
        assertNotEquals(um, mentoria);
    }
}
