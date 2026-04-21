import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValidadorUsuarioTest {

    @Test
    void TestTamanhoMinimo() {
        ValidadorUsuario validador = new ValidadorUsuario();
        assertTrue(validador.validarNomeUsuario("abc"));
    }
    @Test
    void TestTamanhoMaximo() {
        ValidadorUsuario validador = new ValidadorUsuario();
        assertTrue(validador.validarNomeUsuario("abcdefghijklmnopqrst"));
    }
    @Test
    void TestTamanhoInvalido() {
        ValidadorUsuario validador = new ValidadorUsuario();
        assertTrue(!validador.validarNomeUsuario(null));
    }

    @Test
    void TestEmailValido() {
        ValidadorUsuario validador = new ValidadorUsuario();
        assertTrue(validador.validarEmail("usuario@dominio.com"));
    }
    @Test
    void TestEmailInvalido() {
        ValidadorUsuario validador = new ValidadorUsuario();
        assertTrue(!validador.validarEmail("usuario@dominio"));
    }
    @Test
    void TestEmailSemArroba() {
        ValidadorUsuario validador = new ValidadorUsuario();
        assertTrue(!validador.validarEmail("usuariodominio.com"));
    }
    @Test
    void TestEmailNulo() {
        ValidadorUsuario validador = new ValidadorUsuario();
        assertTrue(!validador.validarEmail(null));
    }


    @Test
    void TestSenhaValida() {
        ValidadorUsuario validador = new ValidadorUsuario();
        assertTrue(validador.validarSenha("Senha123"));
    }
    @Test
    void TestSenhaCurta() {
        ValidadorUsuario validador = new ValidadorUsuario();
        assertTrue(!validador.validarSenha("S1a"));
    }
    @Test
    void TestSenhaSemLetras() {
        ValidadorUsuario validador = new ValidadorUsuario();
        assertTrue(!validador.validarSenha("12345678"));
    }
    @Test
    void TestSenhaSemNumeros() {
        ValidadorUsuario validador = new ValidadorUsuario();
        assertTrue(!validador.validarSenha("SenhaSemNumeros"));
    }
    @Test
    void TestSenhaNula() {
        ValidadorUsuario validador = new ValidadorUsuario();
        assertTrue(!validador.validarSenha(null));
    }
    


}
