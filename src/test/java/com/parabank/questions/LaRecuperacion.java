package com.parabank.questions;

import com.parabank.ui.CustomerLookupPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class LaRecuperacion implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        boolean isVisible = CustomerLookupPage.RESULTADO_MENSAJE.resolveFor(actor).isVisible();
        if (!isVisible) {
            return false;
        }
        String mensaje = CustomerLookupPage.RESULTADO_MENSAJE.resolveFor(actor).getText();
        return mensaje.contains("Whatever");
    }       

    public static LaRecuperacion fueExitosa() {
        return new LaRecuperacion();
    }
}
