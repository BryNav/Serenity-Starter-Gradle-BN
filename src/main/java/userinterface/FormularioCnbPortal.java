package userinterface;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;
public class FormularioCnbPortal {
    public static final Target BTN_ACEPTAR_cookies = Target.the("Boton Aceptar Cookies").located(By.id("onetrust-accept-btn-handler"));
    public static final Target IFRAME_CNB = Target.the("iframe micrositio CNB").located(By.cssSelector("iframe.microsite-iframe"));
    public static final Target CHK_FIRMA_ELECTRONICA_SI =Target.the("checkbox firma electrónica SI").located(By.id("input-si"));
    public static final Target CHK_FIRMA_ELECTRONICA_NO = Target.the("checkbox firma electrónica NO").located(By.id("input-no"));


}
