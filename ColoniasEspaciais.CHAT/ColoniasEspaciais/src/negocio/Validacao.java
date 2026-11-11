package negocio;

import java.util.regex.Pattern;

/** Regras de validacao partilhadas por toda a camada de negocio. */
public final class Validacao {
    public static final int TAMANHO_MIN_PASSWORD = 6;
    private static final Pattern EMAIL =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+$");

    private Validacao() {
    }

    /** Valida texto obrigatorio; devolve-o sem espacos nas pontas nem espacos repetidos. */
    public static String texto(String campo, String valor) throws DadosInvalidosException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DadosInvalidosException("O campo '" + campo + "' não pode estar vazio.");
        }
        return valor.trim().replaceAll("\\s+", " ");
    }

    /** Valida o formato do email e devolve-o normalizado (minusculas). */
    public static String email(String valor) throws DadosInvalidosException {
        String e = texto("Email", valor).toLowerCase();
        if (!EMAIL.matcher(e).matches()) {
            throw new DadosInvalidosException("O email '" + e + "' não tem um formato válido.");
        }
        return e;
    }

    public static String password(String valor) throws DadosInvalidosException {
        if (valor == null || valor.length() < TAMANHO_MIN_PASSWORD) {
            throw new DadosInvalidosException(
                    "A password tem de ter pelo menos " + TAMANHO_MIN_PASSWORD + " caracteres.");
        }
        return valor;
    }
}
