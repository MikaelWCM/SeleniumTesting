package tests;

import core.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInfo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.ContasPage;
import pages.HomePage;
import pages.MovimentacaoPage;
import pages.ResumoMensalPage;

import java.util.List;

import static core.DriverFactory.getDriver;

public class SaldoTests extends BaseTest {

    private HomePage homePage = new HomePage();
    private ContasPage  contasPage = new ContasPage();
    private MovimentacaoPage movimentacaoPage = new MovimentacaoPage();

    private static String conta = "Conta com Saldo";
    private static String valor = "50";


    @Test
    public void validaSaldoConta(){

        contasPage.acessaAdicionarContas();
        contasPage.inserirConta(conta);

        movimentacaoPage.acessaCriarMovimentacao();
        movimentacaoPage.inserirMovimentacao("Despesa", "08/11/2025", "08/11/2025", "desc", "Teste Saldo", valor, conta);

        homePage.acessaHome();
        Assertions.assertEquals(valor, homePage.retornaSaldo(By.id("tabelaSaldo"), "Conta", conta, "Saldo"));

    }


}
