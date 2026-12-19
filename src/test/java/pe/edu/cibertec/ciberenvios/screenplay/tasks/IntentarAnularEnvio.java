package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IntentarAnularEnvio implements Task {

    public static IntentarAnularEnvio ahora() {
        return instrumented(IntentarAnularEnvio.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        if (!LoginPage.BTN_ANULAR.resolveAllFor(actor).isEmpty()) {
            actor.attemptsTo(
                    Click.on(LoginPage.BTN_ANULAR)
            );
        }

        actor.attemptsTo(
                WaitUntil.the(LoginPage.ERR_ANULAR, isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}