package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {
    public static final Target CAMPO_CORREO = Target.the("email").located(By.id("input-email"));
    public static final Target CAMPO_CLAVE = Target.the("password").located(By.id("input-password"));
    public static final Target BOTON_LOGIN = Target.the("boton entrar").located(By.cssSelector("input[value='Login']"));
    public static final Target CABECERA_CUENTA = Target.the("titulo cuenta").located(By.xpath("//h2[text()='My Account']"));
    public static final Target ALERTA_ROJA = Target.the("alerta error").located(By.cssSelector(".alert-danger"));
}