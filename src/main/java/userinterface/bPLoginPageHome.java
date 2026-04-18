package userinterface;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;
import net.thucydides.core.webdriver.shadow.ByShadow;

public class bPLoginPageHome {
    public static final Target TXT_USER = Target.the("campo usuario").located(ByShadow.cssSelector("input.input__input-element", "pichincha-input.credentials__username"));
    public static final Target TXT_PASSWORD = Target.the("campo contraseña").located(ByShadow.cssSelector("input.input__input-element--password","pichincha-input.credentials__password"));
    public static final Target BTN_INGRESAR = Target.the("click en boton").located(ByShadow.cssSelector(".button.primary" , ".credentials__button.hydrated"));

    /*uso de shadow*/
    /*Orden CORRECTO: Primer parámetro 🔹 El elemento final al que quieres llegar (lo que vas a escribir / clicar)  Segundo parámetro 🔹 El Shadow Host (el componente que contiene el shadow-root)*/

    public static final Target LBL_NAVEGADOR =Target.the("etiqueta Verifica en tu navegador que estás en Banca Web.").located(By.xpath("//pichincha-typography[normalize-space()='Verifica en tu navegador que estás en Banca Web.']"));




}
