package br.com.jobsonsena.bootcamp.dominio;

/** Curso de um bootcamp. O XP cresce com a carga horária. */
public class Curso extends Conteudo {

    private final int cargaHoraria;

    public Curso(String titulo, String descricao, int cargaHoraria) {
        super(titulo, descricao);
        if (cargaHoraria <= 0) {
            throw new IllegalArgumentException("cargaHoraria deve ser positiva");
        }
        this.cargaHoraria = cargaHoraria;
    }

    @Override
    public double calcularXp() {
        return XP_PADRAO * cargaHoraria;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    @Override
    public String toString() {
        return "Curso{titulo='" + getTitulo() + "', descricao='" + getDescricao()
                + "', cargaHoraria=" + cargaHoraria + "}";
    }
}
