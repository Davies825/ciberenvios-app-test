package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RastrearEnvio implements Task {

    private final String codigo;

    public RastrearEnvio(String codigo) {
        this.codigo = codigo;
    }

    public static RastrearEnvio conCodigo(String codigo) {
        return instrumented(RastrearEnvio.class, codigo);
    }

    @Override
    @Step("{0} rastrea el envío con código #codigo")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(codigo).into(LoginPage.CODIGO_ENVIO),
                Click.on(LoginPage.BTN_RASTREAR)
        );
    }
}