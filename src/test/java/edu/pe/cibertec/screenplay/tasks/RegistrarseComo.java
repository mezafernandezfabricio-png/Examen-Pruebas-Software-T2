package edu.pe.cibertec.screenplay.tasks;

import edu.pe.cibertec.screenplay.ui.RegistroPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class RegistrarseComo implements Task {
    private final String firstName, lastName, email, phone, password;

    public RegistrarseComo(String firstName, String lastName, String email, String phone, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.password = password;
    }

    public static RegistrarseComo conDatos(String firstName, String lastName, String email, String phone, String password) {
        return Tasks.instrumented(RegistrarseComo.class, firstName, lastName, email, phone, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(firstName).into(RegistroPage.TXT_NOMBRE),
                Enter.theValue(lastName).into(RegistroPage.TXT_APELLIDO),
                Enter.theValue(email).into(RegistroPage.TXT_EMAIL),
                Enter.theValue(phone).into(RegistroPage.TXT_FONO),
                Enter.theValue(password).into(RegistroPage.TXT_PASS),
                Enter.theValue(password).into(RegistroPage.TXT_CONFIRMAR),
                Click.on(RegistroPage.CHK_POLITICA),
                Click.on(RegistroPage.BTN_CONTINUAR)
        );
    }
}