package e2e.burguer.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import e2e.burguer.drivers.Driver;
import e2e.burguer.pages.LoginPage;

public class LoginTest {
	
	private WebDriver driver;
	private LoginPage login;
	
	@BeforeEach
	public void setup() {
		driver = Driver.criarDriver();
		login = new LoginPage(driver);
	}
	
	@Test
	public void loginSucessoGestao() {
		login.inserirCredenciais("gestao@e2eburguer.com.br", "Teste@123!");
		login.clicarBtnAcessar();
		
		String confirmLogin = driver.findElement(By.xpath("//h1")).getText();
		assertEquals("Faça seu login", confirmLogin); //texto do h1 alterado (Últimos pedidos para Faça seu login").
	}
	
	@Test
	public void loginSucessoSalao() {
		login.inserirCredenciais("lau@e2eburguer.com.br", "Sinha@123");
		login.clicarBtnAcessar();
		
		Assertions.assertEquals("https://e2eburguer.netlify.app/", driver.getCurrentUrl(), "A URL da página não é a esperada.");
		
	}
	
	@Test
	public void loginCamposVazios() {
		login.inserirCredenciais("", "");
		login.clicarBtnAcessar();
		
		String msgEmailVazio = driver.findElement(By.xpath("//p[text()='O campo de e-mail é obrigatório.']")).getText();
		assertEquals("O campo de e-mail é obrigatório.", msgEmailVazio);
		
		String msgSenhavazia = driver.findElement(By.xpath("//p[text()='O campo de senha é obrigatório.']")).getText();
		assertEquals("O campo de senha é obrigatório.", msgSenhavazia);
	}

	@Test
	public void loginEmailInvalido() {
		login.inserirCredenciais("gestaoe2eburguer.com.br", "Teste@123!");
		login.clicarBtnAcessar();
		
		String msgEmailInvalido = driver.findElement(By.xpath("//p[@class='home_errorText__xwJiK']")).getText();
		assertEquals("Por favor, insira um e-mail válido.", msgEmailInvalido); 
	}
	
	@Test
	public void loginEmailNaoCadastrado() {
		login.inserirCredenciais("tiagao@e2eburguer.com.br", "Teste@123!");
		login.clicarBtnAcessar();
	}
	
	@Test
	public void loginSenhaNaoCadastrada() {
		login.inserirCredenciais("gestao@e2eburguer.com.br", "Quente@123!");
		login.clicarBtnAcessar();
	}
	
	@Test
	public void loginSenhaNaoInvalida() {
		login.inserirCredenciais("gestao@e2eburguer.com.br", "teste@123!");
		login.clicarBtnAcessar();
	}
}

