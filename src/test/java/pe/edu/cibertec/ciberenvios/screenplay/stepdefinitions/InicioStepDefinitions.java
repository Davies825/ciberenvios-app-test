package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Login;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import io.cucumber.java.en.When;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.VerDetalleEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearUltimoEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IntentarAnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class InicioStepDefinitions {

    @Given("que {actor} abre CiberEnvíos")
    public void abreCiberEnvios(Actor actor) {
        actor.attemptsTo(AbrirCiberEnvios.enElLogin());
    }

    @Given("que {actor} ingresó a CiberEnvíos")
    public void anaIngresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.conCredenciales("ana", "Cibertec123")
        );
    }

    @Then("debería ver el título {string}")
    public void deberiaVerElTitulo(String titulo) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.titulo()).isEqualTo(titulo)
        );
    }
    @When("Ana inicia sesión con usuario {string} y contraseña {string}")
    public void anaIniciaSesion(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(usuario, clave)
        );
    }
    @Then("debería ingresar a la pantalla principal")
    public void deberiaIngresarALaPantallaPrincipal() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.bienvenida()).contains("Hola, Ana Flores")
        );
    }
    @Then("debería permanecer en el login")
    public void deberiaPermanecerEnLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.titulo()).isEqualTo("Ingresa a tu cuenta")
        );
    }
    @When("Ana rastrea el envío con código {string}")
    public void anaRastreaElEnvio(String codigo) {
        Actor ana = OnStage.theActorCalled("Ana");
        ana.attemptsTo(
                RastrearEnvio.conCodigo(codigo)
        );
    }
    @Then("el envío debería aparecer como registrado")
    public void elEnvioDeberiaAparecerComoRegistrado() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.estadoDetalle()).isEqualTo("En camino"),
                Ensure.that(Login.codigoDetalle()).isEqualTo("ENV-204518"),
                Ensure.that(Login.mapaVisible()).isTrue()
        );
    }
    @When("registra un envío con los siguientes datos")
    public void registraUnEnvioConLosSiguientesDatos(
            io.cucumber.datatable.DataTable tabla) {

        OnStage.theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.conDatos(tabla.asMap(String.class, String.class))
        );
    }
    @When("Ana registra un envío a Cusco")
    public void anaRegistraUnEnvioACusco() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.aCusco()
        );
    }
    @Then("debería visualizar el comprobante del envío")
    public void deberiaVisualizarElComprobante() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.comprobante()).isEqualTo("Envío registrado")
        );
    }
    @Then("el monto del envío debería ser {string}")
    public void elMontoDelEnvioDeberiaSer(String monto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.montoConstancia()).isEqualTo(monto)
        );
    }
    @When("Ana vuelve al inicio y rastrea el envío registrado")
    public void anaVuelveAlInicioYRastreaElEnvio() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                RastrearUltimoEnvio.ahora()
        );
    }
    @Then("el envío recién registrado debería aparecer correctamente")
    public void elEnvioRecienRegistradoDeberiaAparecer() {
        Actor ana = OnStage.theActorInTheSpotlight();

        ana.attemptsTo(
                Ensure.that(Login.estadoDetalle()).isEqualTo("Registrado"),
                Ensure.that(Login.codigoDetalle())
                        .isEqualTo(ana.recall("codigoEnvio")),
                Ensure.that(Login.mapaVisible()).isTrue()
        );
    }
    @When("Ana intenta anular el envío")
    public void anaIntentaAnularElEnvio() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IntentarAnularEnvio.ahora()
        );
    }

    @Then("debería visualizar el mensaje {string}")
    public void deberiaVisualizarElMensaje(String mensaje) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.errorAnular()).isEqualTo(mensaje)
        );
    }

    @Then("el estado del envío debería mantenerse como {string}")
    public void elEstadoDeberiaMantenerse(String estado) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.estadoDetalle()).isEqualTo(estado)
        );
    }
    @When("Ana anula el envío")
    public void anaAnulaElEnvio() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AnularEnvio.ahora()
        );
    }

    @Then("el estado del envío debería ser {string}")
    public void elEstadoDelEnvioDeberiaSer(String estado) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.estadoDetalle()).isEqualTo(estado)
        );
    }
    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstancia(String monto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.comprobante()).isEqualTo("Envío registrado"),
                Ensure.that(Login.montoConstancia()).isEqualTo(monto)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                RastrearUltimoEnvio.ahora()
        );
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estado) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.estadoDetalle()).isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigo() {
        Actor ana = OnStage.theActorInTheSpotlight();

        ana.attemptsTo(
                Ensure.that(Login.codigoDetalle())
                        .isEqualTo(ana.recall("codigoEnvio"))
        );
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.mapaVisible()).isTrue()
        );
    }

}
