package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class VerDetalleEnvio implements Task {

    public static VerDetalleEnvio delEnvioActivo() {
        return instrumented(VerDetalleEnvio.class);
    }

    @Override
    @Step("{0} consulta el detalle del envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(LoginPage.TARJETA_ACTIVO, isVisible())
                        .forNoMoreThan(15).seconds(),
                Click.on(LoginPage.TARJETA_ACTIVO)
        );
    }
}