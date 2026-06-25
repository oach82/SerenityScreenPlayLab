package com.parabank.stepdefinitions;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

import com.parabank.questions.LaRecuperacion;
import com.parabank.tasks.CustomerLookup;
import com.parabank.tasks.NavegarARecuperarLogin;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Y;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;

/**
 * Step Definitions para el feature de Recuperar Login.
 *
 * Este feature documenta el flujo de preparación ejecutado por RecuperarLoginHook.
 * Si se ejecuta después del Hook (credenciales ya existen), los steps son no-op.
 * Si se ejecuta independientemente, realiza la recuperación de login completa.
 */
public class RecuperarLoginSteps {
    
    @Dado("el usuario navega a la página de recuperación de login")
    public void elUsuarioNavegaALaPaginaDeRecuperacionDeLogin() {
        OnStage.theActorCalled("Usuario").attemptsTo(
            NavegarARecuperarLogin.desdeLaPaginaPrincipal()
        );
    }

    @Cuando("completa el formulario de búsqueda con sus datos personales")
    public void completaElFormularioDeRecuperacionConDatosValidos() {
        OnStage.theActorInTheSpotlight().attemptsTo(
            CustomerLookup.datosPersonales()
        );
    }

    @Y("hace clic en el botón Find My Login Info")
    public void haceClicEnElBotonFindMyLoginInfo() {
        // Incluido en BuscarLoginInfo.performAs()
    }

    @Entonces("el sistema muestra las credenciales recuperadas")
    public void elSistemaMuestraLasCredencialesRecuperadas() {
        OnStage.theActorInTheSpotlight().should(
            seeThat("las credenciales recuperadas son visibles",
            LaRecuperacion.fueExitosa(), is(true))  
        );
    }

}
