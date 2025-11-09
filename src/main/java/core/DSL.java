package core;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.Locale;

import static core.DriverFactory.getDriver;

public class DSL {

    //Returns valores de elementos simples

    public String returnAttribute(String id, String attribute) {
        return getDriver().findElement(By.id(id)).getAttribute(attribute);
    }

    public String returnTextAlert(){
        Alert alert = getDriver().switchTo().alert();
        return alert.getText();
    }

    public Boolean checkRadioButtonSelect(String id){
        return getDriver().findElement(By.id(id)).isSelected();
    }

    public String returnValue(String xpath){
        return getDriver().findElement(By.xpath(xpath)).getText();
    }


    //Click alguma coisa


    public void clickButton(By by){
        getDriver().findElement(by).click();
    }

    public void selectRadioButton(String id){
        getDriver().findElement(By.id(id)).click();
    }

    public void clickLinkByText(String text){
        WebElement link = getDriver().findElement(By.linkText(text));
        link.click();

    }

    //Tabelas

    public void clickTableButton(By by, String colunaA, String valor, String colunaB){
        WebElement table = getDriver().findElement(by);

        int idColuna = returnColumnIndex(colunaA, table);

        int idLinha = returnLineIndex(valor, table, idColuna);

        int idColuna2 = returnColumnIndex(colunaB, table);

        WebElement btn = table.findElement(By.xpath(".//tr["+idLinha+"]/td["+idColuna2+"]"));
        btn.click();
    }

    public void clickTableLink(By by, String colunaA, String valorA, String colunaB, int posicao){
        WebElement table = getDriver().findElement(by);

        int idColuna = returnColumnIndex(colunaA, table);

        int idLinha = returnLineIndex(valorA, table, idColuna);

        int idColuna2 = returnColumnIndex(colunaB, table);

        WebElement linkAcao = table.findElement(By.xpath("//table/tbody/tr["+idLinha+"]/td["+idColuna2+"]/a["+posicao+"]"));
        linkAcao.click();
    }

    public String returnColumnContent(By by, String colunaA, String valor, String colunaB){
        WebElement table = getDriver().findElement(by);

        int idColuna = returnColumnIndex(colunaA, table);

        int idLinha = returnLineIndex(valor, table, idColuna);

        int idColuna2 = returnColumnIndex(colunaB, table);

        WebElement columnContent = table.findElement(By.xpath(".//tr["+idLinha+"]/td["+idColuna2+"]"));

        return  columnContent.getText();
    }

    public String returnColumnFirstContent(By by, String coluna){
        WebElement table = getDriver().findElement(by);

        int idColuna = returnColumnIndex(coluna, table);

        WebElement conteudoColuna = table.findElement(By.xpath("//table/tbody/tr/td["+idColuna+"]"));
        return conteudoColuna.getText();
    }

    public String returnColumnValueSum(By by, String conta, String situacao){
        WebElement table = getDriver().findElement(by);
        List<WebElement> linhas = table.findElements(By.tagName("tr"));
        double soma = 0.0;

        for(WebElement linha:linhas){
            List<WebElement> coluna = linha.findElements(By.tagName("td"));
            if(coluna.size() > 0){
                String contaStr = coluna.get(2).getText();
                String situacaoStr = coluna.get(4).getText();
                String valorStr = coluna.get(3).getText();

                if(contaStr.equals(conta) && situacaoStr.equals(situacao)){
                    valorStr = valorStr.replace("R$", "").replace(" ","").trim();
                    soma += Double.parseDouble(valorStr);
                }
            }
        }
        return String.format("%.2f", soma);

    }

    public void clearTable(By by, By byRemove){
        while (true) {
            try {
                WebElement table = getDriver().findElement(by);
                List<WebElement> linhas = table.findElements(By.tagName("tr"));

                if (linhas.isEmpty()) break;

                WebElement btnRemover = table.findElement(byRemove);
                btnRemover.click();

            } catch (NoSuchElementException e) {
                break;
            }
        }
    }

    public Boolean checkEmptyTable(By by){
        WebElement table = getDriver().findElement(by);
        List<WebElement> linhas = table.findElements(By.xpath("./tbody/tr"));
        boolean empty = false;
        try {
            if (linhas.isEmpty()) {
                empty = true;
            }
        }catch (StaleElementReferenceException e){
        }
        return empty;
    }

    private int returnLineIndex(String valor, WebElement table, int idColuna) {
        List<WebElement> linhas = table.findElements(By.xpath("./tbody/tr/td["+ idColuna +"]"));
        int linhaIndice = -1;
        for(int i = 0; i < linhas.size(); i++){
            if(linhas.get(i).getText().equals(valor)){
                linhaIndice = i+1;
                break;
            }
        }
        return linhaIndice;
    }

    private int returnColumnIndex(String coluna, WebElement table) {
        List<WebElement> colunas = table.findElements(By.xpath(".//th"));
        int colunaIndice = -1;
        for(int i = 0; i < colunas.size(); i++){
            if(colunas.get(i).getText().equals(coluna)){
                colunaIndice = i+1;
                break;
            }
        }
        return colunaIndice;
    }

    //Preenche campos

    public void sendText(String id, String text){
        getDriver().findElement(By.id(id)).clear();
        getDriver().findElement(By.id(id)).sendKeys(text);
    }

    public void selectValue(By by, String value){
        WebElement select = getDriver().findElement(by);
        Select list = new Select(select);
        list.selectByVisibleText(value);
    }

    //Limpa campo

    public void clearTextFild(By by){
        getDriver().findElement(by).clear();
    }


}
