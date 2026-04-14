package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RegistroPage {
    public static final Target TXT_NOMBRE = Target.the("nombre").located(By.id("input-firstname"));
    public static final Target TXT_APELLIDO = Target.the("apellido").located(By.id("input-lastname"));
    public static final Target TXT_EMAIL = Target.the("correo").located(By.id("input-email"));
    public static final Target TXT_FONO = Target.the("telefono").located(By.id("input-telephone"));
    public static final Target TXT_PASS = Target.the("clave").located(By.id("input-password"));
    public static final Target TXT_CONFIRMAR = Target.the("confirmar").located(By.id("input-confirm"));
    public static final Target CHK_POLITICA = Target.the("check").located(By.name("agree"));
    public static final Target BTN_CONTINUAR = Target.the("boton").located(By.cssSelector("input[value='Continue']"));
    public static final Target MSJ_EXITO = Target.the("mensaje exito").located(By.cssSelector("#content h1"));
}