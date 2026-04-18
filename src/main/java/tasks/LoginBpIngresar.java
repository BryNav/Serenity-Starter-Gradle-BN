package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import userinterface.bPLoginPageHome;
import userinterface.sauceDemoPageHome;

public class LoginBpIngresar implements Task {


    public LoginBpIngresar() {
    }

    public static LoginBpIngresar clickIngreso() {
        return Tasks.instrumented(LoginBpIngresar.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor)   {
        actor.attemptsTo(
                Click.on(bPLoginPageHome.BTN_INGRESAR)
        );
        // Pausa manual de 5 segundos
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        String etiqueta1 = Text.of(bPLoginPageHome.LBL_NAVEGADOR).answeredBy(actor);
        if (!etiqueta1.equals("Verifica en tu navegador que estás en Banca Web.")) {
            throw new AssertionError("MENSAJE DEL ELEMENTO: " + etiqueta1);
        }
    }
}
