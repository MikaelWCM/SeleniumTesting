package core;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import pages.ContasPage;
import pages.LoginPage;
import pages.ResumoMensalPage;
import util.TakeScreenshotUtil;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static core.DriverFactory.closeDriver;
import static core.DriverFactory.getDriver;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BaseTest{

    private static LoginPage loginPage;
    private static ContasPage contasPage;
    private static ResumoMensalPage resumoMensalPage;
    private static BasePage basePage;


    @BeforeAll
    public static void setUp(){
        getDriver().get("https://seubarriga.wcaquino.me");
        loginPage = new LoginPage();
        login("mikael@email.com", "Mikael123");

    }

    @AfterEach
    public void print(TestInfo testInfo) throws IOException {

        String nomeTeste = testInfo.getTestMethod().get().getName();
        TakeScreenshotUtil.takeScreenshot(nomeTeste);
    }

    @AfterAll
    public static void close(){
        contasPage = new ContasPage();
        resumoMensalPage = new ResumoMensalPage();
        basePage = new BasePage();

        resumoMensalPage.acessaResumoMensal();
        basePage.limparDadosTabela(By.id("tabelaExtrato"), By.xpath("//tbody//a[contains(@href, 'removerMovimentacao')]"));


        contasPage.acessaListaContas();
        basePage.limparDadosTabela(By.id("tabelaContas"), By.xpath("//tbody//a[contains(@href, 'removerConta')]"));


        closeDriver();
    }

    public static void login(String email, String senha){
        loginPage.preencheEmail(email);
        loginPage.preencheSenha(senha);
        loginPage.clicaBtnEntrar();
    }

    public static String retornaDataAmanha(){
        LocalDate date1 = LocalDate.now();
        LocalDate date2 = date1.plusDays(1);

        return date2.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }


    /*@BeforeEach
    public void setUp(){
        getDriver().get("https://seubarriga.wcaquino.me");
        loginPage = new LoginPage();
        login("mikael@email.com", "Mikael123");

    }

  @AfterEach
    public void finalizar(TestInfo testInfo) throws IOException {

        String nomeTeste = testInfo.getTestMethod().get().getName();
        TakeScreenshotUtil.takeScreenshot(nomeTeste);

        closeDriver();
   }*/



}
