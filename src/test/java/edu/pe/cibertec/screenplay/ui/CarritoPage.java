package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CarritoPage {
    public static final Target BTN_AGREGAR = Target.the("boton carrito")
            .locatedBy("//a[text()='{0}']/ancestor::div[contains(@class, 'product-thumb')]//button[contains(@onclick, 'cart.add')]");
    public static final Target TEXTO_CARRITO = Target.the("total carrito").located(By.id("cart-total"));
    public static final Target VER_CARRITO = Target.the("link ver carrito").locatedBy("//strong[contains(text(), 'View Cart')]");
    public static final Target LISTA_PRODUCTOS = Target.the("items en carrito").located(By.cssSelector(".table-responsive td.text-left a"));
}