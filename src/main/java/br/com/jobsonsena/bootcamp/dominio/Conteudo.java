package br.com.jobsonsena.bootcamp.dominio;

import java.util.Locale;
import java.util.Objects;

/**
 * Conteúdo de um bootcamp.
 *
 * <p>Classe abstrata: define o que todo conteúdo tem (título e descrição) e
 * obriga cada subtipo a dizer como calcula o seu XP. É o ponto de abstração
 * do estudo — quem usa {@code Conteudo} não precisa saber se é curso ou
 * mentoria para somar o XP (polimorfismo).</p>
 */
public abstract class Conteudo {

    protected static final double XP_PADRAO = 10d;

    private final String titulo;
    private final String descricao;

    protected Conteudo(String titulo, String descricao) {
        this.titulo = exigirTexto(titulo, "titulo");
        this.descricao = exigirTexto(descricao, "descricao");
    }

    /** XP concedido ao concluir este conteúdo. Cada subtipo define a regra. */
    public abstract double calcularXp();

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    static String exigirTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " nao pode ser vazio");
        }
        return valor.trim();
    }

    /**
     * Dois conteúdos são o mesmo conteúdo quando têm o mesmo tipo e o mesmo
     * título (sem diferenciar maiúsculas). Isso evita duplicar o mesmo curso
     * ou mentoria dentro de um bootcamp ou na lista de um dev.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Conteudo outro = (Conteudo) o;
        return titulo.toLowerCase(Locale.ROOT)
                .equals(outro.titulo.toLowerCase(Locale.ROOT));
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), titulo.toLowerCase(Locale.ROOT));
    }
}
