package br.com.jobsonsena.bootcamp.dominio;

import java.time.LocalDate;
import java.util.Objects;

/** Mentoria de um bootcamp, com data marcada e XP fixo maior que o padrão. */
public class Mentoria extends Conteudo {

    private static final double XP_BONUS = 20d;

    private final LocalDate data;

    public Mentoria(String titulo, String descricao, LocalDate data) {
        super(titulo, descricao);
        this.data = Objects.requireNonNull(data, "data nao pode ser nula");
    }

    @Override
    public double calcularXp() {
        return XP_PADRAO + XP_BONUS;
    }

    public LocalDate getData() {
        return data;
    }

    @Override
    public String toString() {
        return "Mentoria{titulo='" + getTitulo() + "', descricao='" + getDescricao()
                + "', data=" + data + "}";
    }
}
