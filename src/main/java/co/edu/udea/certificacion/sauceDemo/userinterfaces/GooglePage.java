package co.edu.udea.certificacion.sauceDemo.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.findby.By;

public class GooglePage extends PageObject {

    public static final Target INPUT_TEXT = Target.the("Text box ini").located(By.name("q"));
    public static final Target LINK_TO_UDEA_HOMEPAGE = Target.the("Link to u de a site").locatedBy("//h3[contains(@class, 'LC20lb MBeuO DKV0Md')]");
    public static final Target TITLE_PAGE_UDEA = Target.the("U de A 's Title").locatedBy("//*[@id='layoutContainers']/div/div[2]/div/div[1]/section/div[2]/header");

}