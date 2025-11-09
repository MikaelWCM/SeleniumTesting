package pages;

import core.BasePage;
import org.openqa.selenium.By;

import static core.DriverFactory.getDriver;

public class LoginPage extends BasePage {

    // Tela de Login

    public void clicaLogin(){
        dsl.clickLinkByText("Login");
    }

    public void preencheEmail(String email){
        dsl.sendText("email", email);
    }

    public void preencheSenha(String senha){
        dsl.sendText("senha", senha);
    }

    public void clicaBtnEntrar(){
        dsl.clickButton(By.xpath("//form/button"));

    }

    //Tela de Cadastro de Novo Usuário

    public void clicaNovoUsuario(){
        dsl.clickLinkByText("Novo usuário?");
    }

    public void preencheNome(String nome){
        dsl.sendText("nome", nome);
    }

    public void clicaBtnCadastrar(){
        dsl.clickButton(By.xpath("//form/input[@value='Cadastrar']"));
    }
}
