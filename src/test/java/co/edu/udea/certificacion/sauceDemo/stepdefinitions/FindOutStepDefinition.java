package co.edu.udea.certificacion.sauceDemo.stepdefinitions;

import co.edu.udea.certificacion.sauceDemo.questions.Validation;
import co.edu.udea.certificacion.sauceDemo.tasks.FindThe;
import co.edu.udea.certificacion.sauceDemo.tasks.OpenThe;
import co.edu.udea.certificacion.sauceDemo.userinterfaces.GooglePage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;
import org.hamcrest.Matchers;


import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class FindOutStepDefinition {

    public final Actor sara = Actor.named("sara");
    @Managed(driver = "chrome", uniqueSession = true)
    public WebDriver theDriver;

    @Before
    public void config(){
        sara.can(BrowseTheWeb.with(theDriver));
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("sara");
    }

    @Given("I am in the Google page")
    public void iAmInTheGooglePage() {
        sara.attemptsTo(OpenThe.navigator(new GooglePage()));

    }
    @When("I type u de a words on google search eng")
    public void iTypeUDeAWordsOnGoogleSearchEng() {
        sara.attemptsTo(FindThe.keyWord());
    }
    @Then("I can see the university's official page")
    public void iCanSeeTheUniversitySOfficialPage() {
        GivenWhenThen.then(sara).should(GivenWhenThen.seeThat(Validation.theUdeASite(), Matchers.containsString("Estudiante")));

    }

}
