package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;
import net.serenitybdd.screenplay.Actor;

public class Login {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }
    public static Question<String> bienvenida() {
        return Text.of(LoginPage.BIENVENIDA);
    }
    public static Question<String> errorUsuario() {
        return Text.of(LoginPage.ERROR_USUARIO);
    }

    public static Question<String> errorClave() {
        return Text.of(LoginPage.ERROR_CLAVE);
    }
    public static Question<String> estadoEnvio() {
        return Text.of(LoginPage.ESTADO_ENVIO);
    }

    public static Question<String> detalleEnvio() {
        return Text.of(LoginPage.DETALLE_ENVIO);
    }
    public static Question<String> estadoDetalle() {
        return actor -> Text.of(LoginPage.ESTADO_DETALLE).answeredBy(actor);
    }

    public static Question<String> codigoDetalle() {
        return actor -> Text.of(LoginPage.CODIGO_DETALLE).answeredBy(actor);
    }
    public static Question<Boolean> mapaVisible() {
        return actor -> LoginPage.MAPA.resolveFor(actor).isVisible();
    }
    public static Question<String> comprobante() {
        return actor -> Text.of(LoginPage.MENSAJE_COMPROBANTE).answeredBy(actor);
    }
    public static Question<String> montoConstancia() {
        return actor -> Text.of(LoginPage.MONTO_CONSTANCIA).answeredBy(actor);
    }
    public static Question<String> errorAnular() {
        return actor -> Text.of(LoginPage.ERR_ANULAR).answeredBy(actor);
    }

}
