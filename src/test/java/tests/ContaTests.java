package tests;

import core.BaseTest;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import pages.ContasPage;
import pages.MovimentacaoPage;
import pages.ResumoMensalPage;

import static core.DriverFactory.getDriver;

public class ContaTests extends BaseTest {

    private ContasPage contasPage = new ContasPage();
    private MovimentacaoPage movimentacaoPage = new MovimentacaoPage();

    @Test
    public void inserirConta(){
        contasPage.inserirConta("Mikael");

        contasPage.esperarElemento(By.xpath("//div[@role='alert']"));
        Assertions.assertEquals("Conta adicionada com sucesso!", getDriver().findElement(By.xpath("//div[@role='alert']")).getText());

    }

    @Test
    public void alteraConta(){
        contasPage.inserirConta("MikaelConta");
        contasPage.alterarConta("MikaelConta", "MikaelAtualizado");

        contasPage.esperarElemento(By.xpath("//div[@role='alert']"));
        Assertions.assertEquals("Conta alterada com sucesso!", contasPage.retornaValorDivAlerta(By.xpath("//div[@role='alert']")));
    }

    @Test
    public void inserirContaComMesmoNome(){
        contasPage.inserirConta("MikaelA");
        contasPage.inserirConta("MikaelA");

        contasPage.esperarElemento(By.xpath("//div[@role='alert']"));
        Assertions.assertEquals("Já existe uma conta com esse nome!", contasPage.retornaValorDivAlerta(By.xpath("//div[@role='alert']")));

    }

    @Test
    public void removeContaSemMovimentacao(){
        contasPage.inserirConta("Mikael Removido");
        contasPage.removerConta("Mikael Removido");

        contasPage.esperarElemento(By.xpath("//div[@role='alert']"));
        Assertions.assertEquals("Conta removida com sucesso!", contasPage.retornaValorDivAlerta(By.xpath("//div[@role='alert']")));

    }

    @Test
    public void removeContaComMovimentacao(){
        contasPage.inserirConta("Mikael Mov");
        movimentacaoPage.inserirMovimentacao("Despesa", "04/11/2025", "05/11/2025",
                "Descrição", "Interessado", "200", "Mikael Mov");
        contasPage.removerConta("Mikael Mov");

        contasPage.esperarElemento(By.xpath("//div[@role='alert']"));
        Assertions.assertEquals("Conta em uso na movimentações", contasPage.retornaValorDivAlerta(By.xpath("//div[@role='alert']")));
    }




}
