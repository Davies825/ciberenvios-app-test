package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target TITULO = Target.the("título del login")
            .located(AppiumBy.id("lbl_titulo_login"));

    public static final Target USUARIO = Target.the("campo usuario")
            .located(AppiumBy.id("inp_usuario"));

    public static final Target CLAVE = Target.the("campo contraseña")
            .located(AppiumBy.id("inp_clave"));

    public static final Target BTN_INGRESAR = Target.the("botón ingresar")
            .located(AppiumBy.id("btn_ingresar"));
    public static final Target BIENVENIDA = Target.the("saludo de bienvenida")
            .located(AppiumBy.id("lbl_bienvenida"));
    public static final Target ERROR_USUARIO = Target.the("error de usuario")
            .located(AppiumBy.id("err_usuario"));

    public static final Target ERROR_CLAVE = Target.the("error de contraseña")
            .located(AppiumBy.id("err_clave"));
    public static final Target BTN_ENVIAR = Target.the("botón enviar paquete")
            .located(AppiumBy.id("btn_enviar"));

    public static final Target CODIGO_ENVIO = Target.the("campo código de envío")
            .located(AppiumBy.id("inp_codigo"));

    public static final Target BTN_RASTREAR = Target.the("botón rastrear")
            .located(AppiumBy.id("btn_rastrear"));

    public static final Target TARJETA_ACTIVO = Target.the("tarjeta de envío activo")
            .located(AppiumBy.id("tarjeta_activo"));
    public static final Target DESTINO = Target.the("destino")
            .located(AppiumBy.id("spn_destino"));

    public static final Target PESO = Target.the("peso del paquete")
            .located(AppiumBy.id("inp_peso"));

    public static final Target SERVICIO_EXPRES = Target.the("servicio exprés")
            .located(AppiumBy.id("opc_expres"));

    public static final Target BTN_CONTINUAR = Target.the("botón continuar")
            .located(AppiumBy.id("btn_continuar"));
    public static final Target DESTINATARIO = Target.the("nombre del destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target DNI = Target.the("DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target CELULAR = Target.the("celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target ENTREGA_DOMICILIO = Target.the("entrega a domicilio")
            .located(AppiumBy.id("opc_domicilio"));
    public static final Target CUPON = Target.the("cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target BTN_APLICAR = Target.the("botón aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target PAGO_YAPE = Target.the("pago con Yape")
            .located(AppiumBy.id("opc_yape"));
    public static final Target BTN_ACEPTAR = Target.the("botón aceptar")
            .located(AppiumBy.id("android:id/button1"));

    public static final Target BTN_CANCELAR = Target.the("botón cancelar")
            .located(AppiumBy.id("android:id/button2"));
    public static final Target CODIGO_CONSTANCIA =
            Target.the("código del comprobante")
                    .located(AppiumBy.id("lbl_codigo"));

    public static final Target DESTINATARIO_CONSTANCIA = Target.the("destinatario de constancia")
            .located(AppiumBy.id("lbl_destinatario"));

    public static final Target DESTINO_CONSTANCIA = Target.the("destino de constancia")
            .located(AppiumBy.id("lbl_destino"));

    public static final Target MONTO_CONSTANCIA = Target.the("monto de constancia")
            .located(AppiumBy.id("lbl_monto"));

    public static final Target BTN_VER_ENVIO = Target.the("botón ver envío")
            .located(AppiumBy.id("btn_ver_envio"));

    public static final Target BTN_IR_INICIO = Target.the("botón ir al inicio")
            .located(AppiumBy.id("btn_ir_inicio"));
    public static final Target ESTADO_ENVIO = Target.the("estado del envío")
            .located(AppiumBy.id("lbl_activo_estado"));

    public static final Target DETALLE_ENVIO = Target.the("detalle del envío")
            .located(AppiumBy.id("lbl_activo_detalle"));
    public static final Target ESTADO_DETALLE = Target.the("estado del envío")
            .located(AppiumBy.id("lbl_estado"));

    public static final Target CODIGO_DETALLE = Target.the("código del envío")
            .located(AppiumBy.id("lbl_codigo"));

    public static final Target MAPA = Target.the("mapa de la ruta")
            .located(AppiumBy.id("bloque_mapa"));
    public static final Target BTN_COTIZAR =
            Target.the("botón cotizar")
                    .located(AppiumBy.id("btn_cotizar"));

    public static final Target BTN_PAGAR =
            Target.the("botón pagar")
                    .located(AppiumBy.id("btn_continuar"));
    public static final Target CUSCO =
            Target.the("opción Cusco")
                    .located(AppiumBy.xpath("//*[@text='Cusco']"));
    public static final Target DIRECCION =
            Target.the("dirección de entrega")
                    .located(AppiumBy.id("inp_direccion"));
    public static final Target MENSAJE_COMPROBANTE =
            Target.the("mensaje de envío registrado")
                    .located(AppiumBy.id("lbl_envio_registrado"));
    public static final Target BTN_ANULAR =
            Target.the("botón anular envío")
                    .located(AppiumBy.id("btn_anular"));
    public static final Target ERR_ANULAR =
            Target.the("mensaje de error al anular")
                    .located(AppiumBy.id("err_anular"));
}