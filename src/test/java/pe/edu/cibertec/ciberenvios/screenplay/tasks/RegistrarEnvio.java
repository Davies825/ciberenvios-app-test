package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RegistrarEnvio implements Task {

    public static RegistrarEnvio aCusco() {
        return instrumented(RegistrarEnvio.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(LoginPage.BTN_COTIZAR),
                Click.on(LoginPage.DESTINO),
                Click.on(LoginPage.CUSCO),
                Enter.theValue("2.3").into(LoginPage.PESO),
                Click.on(LoginPage.BTN_COTIZAR),
                Click.on(LoginPage.SERVICIO_EXPRES),
                Click.on(LoginPage.BTN_CONTINUAR),
                Click.on(LoginPage.BTN_CONTINUAR),
                WaitUntil.the(LoginPage.DESTINATARIO, isVisible())
                        .forNoMoreThan(15).seconds(),
                Enter.theValue("Pedro Salas").into(LoginPage.DESTINATARIO),
                Enter.theValue("45678912").into(LoginPage.DNI),
                Enter.theValue("987654321").into(LoginPage.CELULAR),
                Click.on(LoginPage.ENTREGA_DOMICILIO),
                WaitUntil.the(LoginPage.DIRECCION, isVisible())
                        .forNoMoreThan(15).seconds(),
                Enter.theValue("Av. El Sol 315").into(LoginPage.DIRECCION),
                Click.on(LoginPage.BTN_CONTINUAR),
                Enter.theValue("ENVIO10").into(LoginPage.CUPON),
                Click.on(LoginPage.BTN_APLICAR),
                Click.on(LoginPage.PAGO_YAPE),
                Click.on(LoginPage.BTN_CONTINUAR),
                Click.on(LoginPage.BTN_ACEPTAR)

        );
        String codigo = Text.of(LoginPage.CODIGO_CONSTANCIA).answeredBy(actor);
        actor.remember("codigoEnvio", codigo);
    }
}