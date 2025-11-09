package pages;

import core.BasePage;
import org.openqa.selenium.By;

public class ResumoMensalPage extends BasePage {

    public void acessaResumoMensal(){
        esperarElemento(By.xpath("//a[@href='/extrato']"));
        dsl.clickLinkByText("Resumo Mensal");
    }

    public void selecionaMes(String mes) {
        dsl.selectValue(By.id("mes"), mes);
    }

    public void selecionaAno(String ano) {
        dsl.selectValue(By.id("ano"), ano);
    }

    public void realizaFiltro(String mes, String ano){
        dsl.selectValue(By.id("mes"), mes);
        dsl.selectValue(By.id("ano"), ano);
        dsl.clickButton(By.xpath("//input[@type='submit']"));
    }

    public void clicaBtnBuscar(){
        dsl.clickLinkByText("Buscar");
    }

    public Boolean verificaTabelaVazia(By table){
        return dsl.checkEmptyTable(table);
    }
}
