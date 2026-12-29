package br.com.jobsonsena.bootcamp.dominio;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/**
 * Um dev participando de bootcamps.
 *
 * <p>Ao se inscrever, recebe os conteúdos do bootcamp na ordem da trilha.
 * {@link #progredir()} conclui sempre o próximo conteúdo inscrito, e o XP
 * total soma o {@link Conteudo#calcularXp()} de cada concluído — sem o dev
 * precisar saber se era curso ou mentoria.</p>
 */
public class Dev {

    private final String nome;
    private final Set<BootCamp> bootCampsInscritos = new LinkedHashSet<>();
    private final Set<Conteudo> conteudosInscritos = new LinkedHashSet<>();
    private final Set<Conteudo> conteudosConcluidos = new LinkedHashSet<>();

    public Dev(String nome) {
        this.nome = Conteudo.exigirTexto(nome, "nome");
    }

    /**
     * Inscreve o dev em um bootcamp e adiciona os conteúdos dele à trilha.
     * Conteúdos já concluídos não voltam para a lista de inscritos.
     *
     * @return {@code false} se o dev já estava inscrito neste bootcamp
     * @throws IllegalStateException se o bootcamp ainda não tem conteúdos
     */
    public boolean inscreverBootCamp(BootCamp bootCamp) {
        Objects.requireNonNull(bootCamp, "bootCamp nao pode ser nulo");
        if (bootCamp.getConteudos().isEmpty()) {
            throw new IllegalStateException(
                    "BootCamp '" + bootCamp.getNome() + "' ainda nao tem conteudos");
        }
        if (!bootCampsInscritos.add(bootCamp)) {
            return false;
        }
        bootCamp.registrarDev(this);
        for (Conteudo conteudo : bootCamp.getConteudos()) {
            if (!conteudosConcluidos.contains(conteudo)) {
                conteudosInscritos.add(conteudo);
            }
        }
        return true;
    }

    /**
     * Conclui o próximo conteúdo da trilha, na ordem de inscrição.
     *
     * @return o conteúdo concluído
     * @throws IllegalStateException se não há conteúdo inscrito para concluir
     */
    public Conteudo progredir() {
        if (conteudosInscritos.isEmpty()) {
            throw new IllegalStateException(
                    nome + " nao esta matriculado em nenhum conteudo");
        }
        Conteudo proximo = conteudosInscritos.iterator().next();
        conteudosInscritos.remove(proximo);
        conteudosConcluidos.add(proximo);
        return proximo;
    }

    /** XP total dos conteúdos concluídos. Zero se nada foi concluído. */
    public double calcularTotalXp() {
        return conteudosConcluidos.stream()
                .mapToDouble(Conteudo::calcularXp)
                .sum();
    }

    public String getNome() {
        return nome;
    }

    /** Conteúdos ainda por concluir, na ordem da trilha, somente leitura. */
    public Set<Conteudo> getConteudosInscritos() {
        return Collections.unmodifiableSet(conteudosInscritos);
    }

    /** Conteúdos já concluídos, na ordem de conclusão, somente leitura. */
    public Set<Conteudo> getConteudosConcluidos() {
        return Collections.unmodifiableSet(conteudosConcluidos);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Dev outro = (Dev) o;
        return nome.toLowerCase(Locale.ROOT).equals(outro.nome.toLowerCase(Locale.ROOT));
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome.toLowerCase(Locale.ROOT));
    }

    @Override
    public String toString() {
        return "Dev{nome='" + nome + "', xp=" + calcularTotalXp() + "}";
    }
}
