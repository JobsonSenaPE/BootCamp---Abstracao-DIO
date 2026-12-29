package br.com.jobsonsena.bootcamp.dominio;

import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/**
 * Um bootcamp: nome, descrição, período de 45 dias, conteúdos em ordem e os
 * devs inscritos.
 *
 * <p>Os conteúdos ficam em {@link LinkedHashSet}: sem duplicados e na ordem
 * em que foram adicionados, que é a ordem de progressão do dev.</p>
 */
public class BootCamp {

    private static final int DURACAO_EM_DIAS = 45;

    private final String nome;
    private final String descricao;
    private final LocalDate dataInicial;
    private final LocalDate dataFinal;
    private final Set<Conteudo> conteudos = new LinkedHashSet<>();
    private final Set<Dev> devsInscritos = new LinkedHashSet<>();

    public BootCamp(String nome, String descricao) {
        this(nome, descricao, LocalDate.now());
    }

    public BootCamp(String nome, String descricao, LocalDate dataInicial) {
        this.nome = Conteudo.exigirTexto(nome, "nome");
        this.descricao = Conteudo.exigirTexto(descricao, "descricao");
        this.dataInicial = Objects.requireNonNull(dataInicial, "dataInicial nao pode ser nula");
        this.dataFinal = dataInicial.plusDays(DURACAO_EM_DIAS);
    }

    /**
     * Adiciona um conteúdo ao fim da trilha.
     *
     * @return {@code false} se um conteúdo do mesmo tipo e título já existir
     */
    public boolean adicionarConteudo(Conteudo conteudo) {
        Objects.requireNonNull(conteudo, "conteudo nao pode ser nulo");
        return conteudos.add(conteudo);
    }

    /** Registra um dev inscrito. Chamado por {@link Dev#inscreverBootCamp}. */
    boolean registrarDev(Dev dev) {
        return devsInscritos.add(dev);
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDataInicial() {
        return dataInicial;
    }

    public LocalDate getDataFinal() {
        return dataFinal;
    }

    /** Conteúdos na ordem da trilha, somente leitura. */
    public Set<Conteudo> getConteudos() {
        return Collections.unmodifiableSet(conteudos);
    }

    /** Devs inscritos, somente leitura. */
    public Set<Dev> getDevsInscritos() {
        return Collections.unmodifiableSet(devsInscritos);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BootCamp outro = (BootCamp) o;
        return nome.toLowerCase(Locale.ROOT).equals(outro.nome.toLowerCase(Locale.ROOT))
                && dataInicial.equals(outro.dataInicial);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome.toLowerCase(Locale.ROOT), dataInicial);
    }

    @Override
    public String toString() {
        return "BootCamp{nome='" + nome + "', dataInicial=" + dataInicial
                + ", dataFinal=" + dataFinal + ", conteudos=" + conteudos.size() + "}";
    }
}
