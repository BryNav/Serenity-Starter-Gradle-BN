package tasks;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import userinterface.FormularioCnbPortal;
import net.serenitybdd.screenplay.actions.Switch;
import org.openqa.selenium.By;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.*;



public class ConfirmarFirmaCnb implements Task {

    public ConfirmarFirmaCnb() {
    }
    public static ConfirmarFirmaCnb confirmarSi() {
        return Tasks.instrumented(ConfirmarFirmaCnb.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor)   {
        actor.attemptsTo(
                // 1️⃣ esperar que el iframe exista
                WaitUntil.the(By.cssSelector("iframe.microsite-iframe"), isPresent())
                        .forNoMoreThan(15).seconds(),

                // 2️⃣ cambiar al iframe
                Switch.toFrame(0),

                // 3️⃣ esperar el checkbox (CLAVE)
                WaitUntil.the(FormularioCnbPortal.CHK_FIRMA_ELECTRONICA_SI, isClickable())
                        .forNoMoreThan(15).seconds(),

                // 4️⃣ click
                Click.on(FormularioCnbPortal.CHK_FIRMA_ELECTRONICA_SI),

                // 5️⃣ volver
                Switch.toDefaultContext()
        );

    }

}
