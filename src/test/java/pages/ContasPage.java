package pages;

import core.BasePage;
import org.openqa.selenium.By;

public class ContasPage extends BasePage {

    //  Adicionar conta

    public void preencheNome(String nome){
        dsl.sendText("nome", nome);
    }

    public void clicaBtnSalvar(){
        dsl.clickButton(By.xpath("//div[@class='btn-group']/button"));
    }

    public void acessaAdicionarContas(){
        esperarElemento(By.linkText("Contas"));
        dsl.clickLinkByText("Contas");
        esperarElemento(By.linkText("Adicionar"));
        dsl.clickLinkByText("Adicionar");
    }

    public void editaNome(String nome){
        dsl.clearTextFild(By.id("nome"));
        dsl.sendText("nome", nome);
    }

    public void inserirConta(String conta){
        acessaAdicionarContas();
        preencheNome(conta);
        clicaBtnSalvar();

    }

    public void alterarConta(String conta, String contaAtualizada){
        acessaListaContas();
        clicaBtnAlterarConta(By.id("tabelaContas"),"Conta", conta, "Ações");
        editaNome(contaAtualizada);
        clicaBtnSalvar();

    }

    public void removerConta(String conta){
        acessaListaContas();
        clicaBtnRemoveConta(By.id("tabelaContas"),"Conta", conta, "Ações");

    }


    //  Listar Contas

    public void acessaListaContas(){
        esperarElemento(By.linkText("Contas"));
        dsl.clickLinkByText("Contas");
        esperarElemento(By.linkText("Listar"));
        dsl.clickLinkByText("Listar");
    }

    public void clicaBtnAlterarConta(By by, String colunaA, String valorA, String colunaB){
        dsl.clickTableLink(by, colunaA, valorA, colunaB, 1);
    }

    public String retornaNomeDeConta(int linha){
        return dsl.returnValue("//table/tbody/tr["+linha+"]/td[1]");
    }

    public void clicaBtnRemoveConta(By by, String colunaA, String valorA, String colunaB){
        dsl.clickTableLink(by, colunaA, valorA, colunaB, 2);
    }


}
