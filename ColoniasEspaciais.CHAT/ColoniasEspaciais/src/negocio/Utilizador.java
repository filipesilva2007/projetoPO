package negocio;

import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * Classe abstrata com o que e comum a todos os utilizadores do sistema:
 * identificacao, nome, email e credenciais (a password nunca e guardada em claro).
 */
public abstract class Utilizador implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private String nome;
    private String email;
    private String salt;
    private String hashPassword;

    protected Utilizador(int id, String nome, String email, String password)
            throws DadosInvalidosException {
        this.id = id;
        this.nome = Validacao.texto("Nome completo", nome);
        this.email = Validacao.email(email);
        definirPassword(password);
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    /** Alteracoes de dados passam pelo SistemaColonias (que garante a unicidade do email). */
    void setNome(String nome) throws DadosInvalidosException {
        this.nome = Validacao.texto("Nome completo", nome);
    }

    void setEmail(String email) throws DadosInvalidosException {
        this.email = Validacao.email(email);
    }

    public final void definirPassword(String nova) throws DadosInvalidosException {
        Validacao.password(nova);
        this.salt = gerarSalt();
        this.hashPassword = calcularHash(salt, nova);
    }

    public final boolean verificarPassword(String tentativa) {
        if (tentativa == null) {
            return false;
        }
        byte[] esperado = hashPassword.getBytes(StandardCharsets.UTF_8);
        byte[] obtido = calcularHash(salt, tentativa).getBytes(StandardCharsets.UTF_8);
        return MessageDigest.isEqual(esperado, obtido);
    }

    /** Nome do perfil ("Administrador", "Gestor de Colónia", "Habitante"). */
    public abstract String getPerfil();

    private static String gerarSalt() {
        byte[] bytes = new byte[16];
        new SecureRandom().nextBytes(bytes);
        return Base64.getEncoder().encodeToString(bytes);
    }

    private static String calcularHash(String salt, String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest((salt + password).getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 indisponível", e);
        }
    }

    @Override
    public String toString() {
        return getPerfil() + " #" + id + " - " + nome + " <" + email + ">";
    }
}
