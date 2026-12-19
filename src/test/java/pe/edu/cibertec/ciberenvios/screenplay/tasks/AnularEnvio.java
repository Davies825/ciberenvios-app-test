package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    public static AnularEnvio ahora() {
        return instrumented(AnularEnvio.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(LoginPage.BTN_ANULAR),
                WaitUntil.the(LoginPage.BTN_ACEPTAR, isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(LoginPage.BTN_ACEPTAR),
                WaitUntil.the(LoginPage.ESTADO_DETALLE, isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}