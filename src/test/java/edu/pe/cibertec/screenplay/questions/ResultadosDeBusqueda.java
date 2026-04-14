package edu.pe.cibertec.screenplay.questions;

import edu.pe.cibertec.screenplay.ui.BusquedaPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import java.util.List;

public class ResultadosDeBusqueda implements Question<List<String>> {

    public static ResultadosDeBusqueda titulos() {
        return new ResultadosDeBusqueda();
    }

    @Override
    public List<String> answeredBy(Actor actor) {
        return BusquedaPage.TITULOS_PRODUCTOS.resolveAllFor(actor).texts();
    }
}