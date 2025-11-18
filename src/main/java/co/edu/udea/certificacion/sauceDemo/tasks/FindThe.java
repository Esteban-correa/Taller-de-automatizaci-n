package co.edu.udea.certificacion.sauceDemo.tasks;

import co.edu.udea.certificacion.sauceDemo.interactions.EnterThe;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;


public class FindThe implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(EnterThe.wordToFine());
    }
    public static  FindThe keyWord(){
        return Tasks.instrumented(FindThe.class);
    }
}
