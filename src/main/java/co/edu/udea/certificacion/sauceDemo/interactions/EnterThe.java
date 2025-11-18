package co.edu.udea.certificacion.sauceDemo.interactions;

import co.edu.udea.certificacion.sauceDemo.utils.WaitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.openqa.selenium.Keys;

import static co.edu.udea.certificacion.sauceDemo.userinterfaces.GooglePage.INPUT_TEXT;
import static co.edu.udea.certificacion.sauceDemo.userinterfaces.GooglePage.LINK_TO_UDEA_HOMEPAGE;

public class EnterThe implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        //todo activity
        // type the U de A word
        // Enter the Enter
        // Click on the U de A site link
        actor.attemptsTo(Enter.theValue("U de A").into(INPUT_TEXT));
        actor.attemptsTo(Enter.keyValues(Keys.RETURN).into(INPUT_TEXT));
        WaitTime.putWaitTimeOf(8000);
        actor.attemptsTo(Click.on(LINK_TO_UDEA_HOMEPAGE));

    }
    public static EnterThe wordToFine(){
        return Tasks.instrumented(EnterThe.class);
    }
}