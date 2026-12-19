package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RastrearUltimoEnvio implements Task {

    public static RastrearUltimoEnvio ahora() {
        return instrumented(RastrearUltimoEnvio.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String codigo = actor.recall("codigoEnvio");

        actor.attemptsTo(
                Click.on(LoginPage.BTN_IR_INICIO),
                Enter.theValue(codigo).into(LoginPage.CODIGO_ENVIO),
                Click.on(LoginPage.BTN_RASTREAR)
        );
    }
}