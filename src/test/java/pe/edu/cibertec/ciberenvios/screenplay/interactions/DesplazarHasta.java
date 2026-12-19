package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.webdriver.WebDriverFacade;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Baja por la pantalla hasta que el elemento con ese id quede a la vista. */
public class DesplazarHasta implements Interaction {

    private final String id;

    public DesplazarHasta(String id) {
        this.id = id;
    }

    public static DesplazarHasta elId(String id) {
        return instrumented(DesplazarHasta.class, id);
    }

    @Override
    @Step("{0} se desplaza hasta '#id'")
    public <T extends Actor> void performAs(T actor) {
        WebDriverFacade facade = (WebDriverFacade) BrowseTheWeb.as(actor).getDriver();
        AndroidDriver driver = (AndroidDriver) facade.getProxiedDriver();
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true).instance(0))"
                            + ".scrollIntoView(new UiSelector().resourceIdMatches(\".*:id/" + id + "\"))"));
        } catch (RuntimeException e) {
            // Si la pantalla no se desplaza, el elemento ya está a la vista.
        }
    }
}
