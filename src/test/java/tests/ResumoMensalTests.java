package tests;

import core.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import pages.ResumoMensalPage;

public class ResumoMensalTests extends BaseTest {

   private ResumoMensalPage resumoMensalPage = new ResumoMensalPage();

    @Test
    public void verificaTabelaExtratoVazia(){

        resumoMensalPage.acessaResumoMensal();
        resumoMensalPage.realizaFiltro("Novembro", "2025");

        Boolean vazia = resumoMensalPage.verificaTabelaVazia(By.id("tabelaExtrato"));

        Assertions.assertTrue(vazia);
    }

}
