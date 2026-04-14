package edu.pe.cibertec.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BusquedaPage {
    public static final Target BARRA_BUSCAR = Target.the("buscador").located(By.name("search"));
    public static final Target LUPA = Target.the("boton buscar").located(By.cssSelector(".btn-default.btn-lg"));
    public static final Target TITULOS_PRODUCTOS = Target.the("nombres productos").located(By.cssSelector(".product-layout h4 a"));
    public static final Target MSJ_SIN_RESULTADOS = Target.the("msj vacio").located(By.cssSelector("#content p:nth-of-type(2)"));
}