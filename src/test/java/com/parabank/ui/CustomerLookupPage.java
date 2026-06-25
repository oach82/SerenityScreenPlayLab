package com.parabank.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

/**
 * Locators para la recuperacion de contraseña.
 * URL: /parabank/lookup.htm
 *
 * El formulario crea una cuenta nueva y devuelve el username generado.
 * ParaBank permite elegir username y password libremente en el registro.
 */
public class CustomerLookupPage {

    // ── Enlace desde login ─────────────────────────────────────────────────
    public static final Target FORGOT_LINK =
            Target.the("enlace Forgot login info?").located(By.linkText("Forgot login info?"));

    // ── Campos del formulario ──────────────────────────────────────────────
    public static final Target FIRST_NAME =
            Target.the("campo First Name").located(By.id("firstName"));

    public static final Target LAST_NAME =
            Target.the("campo Last Name").located(By.id("lastName"));

    public static final Target ADDRESS =
            Target.the("campo Address").located(By.id("address.street"));

    public static final Target CITY =
            Target.the("campo City").located(By.id("address.city"));

    public static final Target STATE =
            Target.the("campo State").located(By.id("address.state"));

    public static final Target ZIP_CODE =
            Target.the("campo Zip Code").located(By.id("address.zipCode"));

    public static final Target SSN =
            Target.the("campo SSN").located(By.id("ssn"));

    // ── Botón de envío ─────────────────────────────────────────────────────
    public static final Target FIND_MY_LOGIN_INFO_BUTTON =
            Target.the("botón Find My Login Info").located(By.cssSelector("input[value='Find My Login Info']"));

    // ── Mensaje de resultado ───────────────────────────────────────────────
    public static final Target RESULTADO_MENSAJE =
            Target.the("titulo del resultado").located(By.cssSelector("#rightPanel h1.title"));
   
}
