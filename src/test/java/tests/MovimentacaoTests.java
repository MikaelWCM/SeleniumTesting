package tests;

import core.BaseTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.ContasPage;
import pages.MovimentacaoPage;

import java.util.stream.Stream;

public class MovimentacaoTests extends BaseTest {

    private MovimentacaoPage movimentacaoPage = new MovimentacaoPage();
    private ContasPage contasPage = new ContasPage();
    private static Boolean cadastroAuxiliar = false;


    public static Stream<Arguments> dadosParaValidacaoMovimentacao(){
        return Stream.of(
                Arguments.of("Despesa", "", "05/11/2025", "Descrição Teste", "Mikael Miranda", "1000", "Mikael Regra Mov", "Data da Movimentação é obrigatório"),
                Arguments.of("Despesa", "05/11/2025", "", "Descrição Teste", "Mikael Miranda", "1000", "Mikael Regra Mov","Data do pagamento é obrigatório"),
                Arguments.of("Despesa", "05/11/2025", "05/11/2025", "", "Mikael Miranda", "1000", "Mikael Regra Mov","Descrição é obrigatório"),
                Arguments.of("Despesa", "05/11/2025", "05/11/2025", "Descrição Teste", "", "1000", "Mikael Regra Mov","Interessado é obrigatório"),
                Arguments.of("Despesa", "05/11/2025", "05/11/2025", "Descrição Teste", "Mikael Miranda", "", "Mikael Regra Mov","Valor é obrigatório"),
                Arguments.of("Despesa", "05/11/2025", "05/11/2025", "Descrição Teste", "Mikael Miranda", "Valor", "Mikael Regra Mov","Valor deve ser um número"),
                Arguments.of("Despesa", retornaDataAmanha(), "05/11/2025", "Descrição Teste", "Mikael Miranda", "1000", "Mikael Regra Mov","Data da Movimentação deve ser menor ou igual à data atual")
        );
    }

    @ParameterizedTest
    @MethodSource("dadosParaValidacaoMovimentacao")
    @DisplayName("validaRegrasMovimentacao")
    public void validaRegrasMovimentacao(String tipo, String dataMovimentacao, String dataPagamento, String desc, String interessado, String valor, String conta, String mensagemRetorno){

        if(!cadastroAuxiliar){
            contasPage.inserirConta("Mikael Regra Mov");
            cadastroAuxiliar = true;
        }
        movimentacaoPage.inserirMovimentacao(tipo, dataMovimentacao, dataPagamento, desc, interessado, valor, conta);

        movimentacaoPage.esperarElemento(By.xpath("//div[@role='alert']//li[1]"));
        Assertions.assertEquals(mensagemRetorno, movimentacaoPage.retornaValorDivAlerta(By.xpath("//div[@role='alert']//li[1]")));
    }


    @Test
    public void criarMovimentacao() {
        contasPage.inserirConta("Mikael Movimentacao Teste");

        movimentacaoPage.inserirMovimentacao("Despesa", "05/11/2025", "05/11/2025",
                "Descrição Teste", "Mikael", "10","Mikael Movimentacao Teste");


        movimentacaoPage.esperarElemento(By.xpath("//div[@role='alert']"));
        Assertions.assertEquals("Movimentação adicionada com sucesso!", movimentacaoPage.retornaValorDivAlerta(By.xpath("//div[@role='alert']")));
    }
}
