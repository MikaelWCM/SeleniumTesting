package pages;

import core.BasePage;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    public void acessaHome(){
        esperarElemento(By.xpath("//a[@href='/']"));
        dsl.clickLinkByText("Home");
    }

    public String retornaSaldo(By by, String colunaA, String valor, String colunaB){
        return dsl.returnColumnContent(by, colunaA, valor, colunaB);
    }

}
