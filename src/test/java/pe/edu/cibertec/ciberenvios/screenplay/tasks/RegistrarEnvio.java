package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    private final Map<String, String> datos;

    public RegistrarEnvio() {
        this(Map.of(
                "destino", "Cusco",
                "peso", "2.3",
                "servicio", "Exprés",
                "destinatario", "Pedro Salas",
                "dni", "45678912",
                "celular", "987654321",
                "entrega", "Entrega a domicilio",
                "direccion", "Av. El Sol 315",
                "cupon", "ENVIO10",
                "pago", "Yape"
        ));
    }

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = datos;
    }

    public static RegistrarEnvio aCusco() {
        return instrumented(RegistrarEnvio.class);
    }

    public static RegistrarEnvio conDatos(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(LoginPage.BTN_COTIZAR),
                Click.on(LoginPage.DESTINO),
                Click.on(LoginPage.CUSCO),
                Enter.theValue(datos.get("peso")).into(LoginPage.PESO),
                Click.on(LoginPage.BTN_COTIZAR),
                Click.on(LoginPage.SERVICIO_EXPRES),
                Click.on(LoginPage.BTN_CONTINUAR),
                Click.on(LoginPage.BTN_CONTINUAR),

                WaitUntil.the(LoginPage.DESTINATARIO, isVisible())
                        .forNoMoreThan(15).seconds(),

                Enter.theValue(datos.get("destinatario"))
                        .into(LoginPage.DESTINATARIO),
                Enter.theValue(datos.get("dni")).into(LoginPage.DNI),
                Enter.theValue(datos.get("celular")).into(LoginPage.CELULAR),
                Click.on(LoginPage.ENTREGA_DOMICILIO),

                WaitUntil.the(LoginPage.DIRECCION, isVisible())
                        .forNoMoreThan(15).seconds(),

                Enter.theValue(datos.get("direccion"))
                        .into(LoginPage.DIRECCION),
                Click.on(LoginPage.BTN_CONTINUAR),
                Enter.theValue(datos.get("cupon")).into(LoginPage.CUPON),
                Click.on(LoginPage.BTN_APLICAR),
                Click.on(LoginPage.PAGO_YAPE),
                Click.on(LoginPage.BTN_CONTINUAR),
                Click.on(LoginPage.BTN_ACEPTAR)
        );

        String codigo = Text.of(LoginPage.CODIGO_CONSTANCIA)
                .answeredBy(actor);

        actor.remember("codigoEnvio", codigo);
    }
}