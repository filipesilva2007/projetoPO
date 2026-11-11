package negocio;

import java.io.Serializable;
import java.time.LocalDate;

/** Informacao obtida por um habitante durante uma missao. Imutavel. */
public class Descoberta implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final Missao missao;
    private final Habitante habitante;
    private final TipoDescoberta tipo;
    private final LocalDate data;
    private final String descricao;

    Descoberta(int id, Missao missao, Habitante habitante, TipoDescoberta tipo,
               LocalDate data, String descricao) {
        this.id = id;
        this.missao = missao;
        this.habitante = habitante;
        this.tipo = tipo;
        this.data = data;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public Missao getMissao() {
        return missao;
    }

    public Habitante getHabitante() {
        return habitante;
    }

    public TipoDescoberta getTipo() {
        return tipo;
    }

    public LocalDate getData() {
        return data;
    }

    public String getDescricao() {
        return descricao;
    }

    /** Duas descobertas sao equivalentes se tiverem o mesmo autor, tipo, data e descricao. */
    boolean equivale(Habitante h, TipoDescoberta t, LocalDate d, String desc) {
        return habitante == h && tipo == t && data.equals(d) && descricao.equalsIgnoreCase(desc);
    }

    @Override
    public String toString() {
        return "Descoberta #" + id + " [" + tipo + "] " + data + " - " + descricao;
    }
}
