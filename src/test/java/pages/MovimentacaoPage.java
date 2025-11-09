package pages;

import core.BasePage;
import org.openqa.selenium.By;

public class MovimentacaoPage extends BasePage {

    public void acessaCriarMovimentacao(){
        esperarElemento(By.xpath("//a[@href='/movimentacao']"));
        dsl.clickLinkByText("Criar Movimentação");
    }

    public void selecionaTipoMovimentacao(String tipo){
        dsl.selectValue(By.id("tipo"), tipo);
    }

    public void preencheDataMovimentacao(String data){
        dsl.sendText("data_transacao", data);
    }

    public void preencheDataPagamento(String data){
        dsl.sendText("data_pagamento", data);
    }

    public void preencheDescricao(String descricao){
        dsl.sendText("descricao", descricao);
    }

    public void preencheInteressado(String interessado){
        dsl.sendText("interessado", interessado);
    }

    public void preencheValor(String valor){
        dsl.sendText("valor", valor);
    }

    public void selecionaConta(String conta){
        dsl.selectValue(By.id("conta"), conta);
    }

    public void selecionaSituacaoPago(){
        dsl.selectRadioButton("status_pago");
    }

    public void selecionaSituacaoPendente(){
        dsl.selectRadioButton("status_pendente");
    }

    public void clicaBotaoSalvar(){
        dsl.clickButton(By.xpath("//button[@type='submit']"));
    }
    
    public void inserirMovimentacao(String tipoMov, String dataMov, String dataPagamento, String desc, String interessado, String valor, String conta){
        acessaCriarMovimentacao();
        selecionaTipoMovimentacao(tipoMov);
        preencheDataMovimentacao(dataMov);
        preencheDataPagamento(dataPagamento);
        preencheDescricao(desc);
        preencheInteressado(interessado);
        preencheValor(valor);
        selecionaConta(conta);
        selecionaSituacaoPago();
        clicaBotaoSalvar();
        
    }
}


