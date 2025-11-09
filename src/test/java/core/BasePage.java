package core;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.time.Duration;

import static core.DriverFactory.getDriver;

public class BasePage {

    protected DSL dsl;

    public BasePage() {
        dsl = new DSL();
    }


    public void esperarElemento(By by){
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(30));
        wait.until(ExpectedConditions.presenceOfElementLocated(by));

    }

    public String retornaValorDivAlerta(By by){
        return getDriver().findElement(by).getText();
    }

    public void limparDadosTabela(By by, By byRemove){
        dsl.clearTable(by, byRemove);
    }

}
