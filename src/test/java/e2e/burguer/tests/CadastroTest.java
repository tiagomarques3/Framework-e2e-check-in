package e2e.burguer.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import e2e.burguer.drivers.Driver;
import e2e.burguer.pages.CadastroPage;

public class CadastroTest {

	private WebDriver driver;
	private CadastroPage register;

	@BeforeEach
	public void setup() {
		driver = Driver.criarDriver();
		register = new CadastroPage(driver);
	}

	@Test
	public void CadastroSucessoGestao() { // CADASTRO REALIZADO COM SUCESSO
		register.facaSeuCadastro();
		register.preencherCredenciais("Marcos Aurora", "batata@e2eburguer.com.br", "Snha@123", "Snha@123");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

	}

	@Test
	public void CadastroSucessoSalao() { // CADASTRO REALIZADO COM SUCESSO
		register.facaSeuCadastro();
		register.preencherCredenciais("Cleia Aurora", "lau@e2eburguer.com.br", "Sinha@123", "Sinha@123");
		register.selectPerfilSalao();
		register.clicarBtnCadastrar();
	}

	@Test
	public void CadastroSucessoSenha12() { // CADASTRO REALIZADO COM SUCESSO
		register.facaSeuCadastro();
		register.preencherCredenciais("Junior Gales", "juga@e2eburguer.com.br", "Bahia@123&*(", "Bahia@123&*(");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();
	}

	@Test
	public void CadastroNomeVazio() {
		register.facaSeuCadastro();
		register.preencherCredenciais("", "", "", "");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

		String msgNomeVazio = driver.findElement(By.xpath("//p[text()='O campo de nome é obrigatório.']")).getText();
		assertEquals("O campo de nome é obrigatório.", msgNomeVazio);

		String msgEmailVazio = driver.findElement(By.xpath("//p[text()='O campo de e-mail é obrigatório.']")).getText();
		assertEquals("O campo de e-mail é obrigatório.", msgEmailVazio);

		String msgSenhalVazia = driver.findElement(By.xpath("//p[text()='O campo de senha é obrigatório.']")).getText();
		assertEquals("O campo de senha é obrigatório.", msgSenhalVazia);

		String msgConfSenhaVazia = driver.findElement(By.xpath("//p[text()='Confirme sua senha.']")).getText();
		assertEquals("Confirme sua senha.", msgConfSenhaVazia);
	}

	@Test
	public void CadastroSemSobrenome() {
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir", "valdoir@e2eburguer.com.br", "Vald@123", "Vald@123");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

		String msgSemSobrenome = driver.findElement(By.xpath("//p[text()='Preencha com nome e sobrenome.']")).getText();
		assertEquals("Preencha com nome e sobrenome.", msgSemSobrenome);
	}

	@Test
	public void CadastroEmailSemNome() {
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir Simas", "@e2eburguer.com.br", "Vald@123", "Vald@123");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

		String msgSemSobrenome = driver.findElement(By.xpath("//p[text()='Por favor, insira um e-mail válido.']"))
				.getText();
		assertEquals("Por favor, insira um e-mail válido.", msgSemSobrenome);
	}

	@Test
	public void CadastroEmailSemArroba() {
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir Simas", "simase2eburguer.com.br", "Vald@123", "Vald@123");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

		String msgSemA = driver.findElement(By.xpath("//p[text()='Por favor, insira um e-mail válido.']")).getText();
		assertEquals("Por favor, insira um e-mail válido.", msgSemA);
	}

	@Test
	public void CadastroEmailSemDominio() { // BUG - PERMITE CADASTRAR SEM DOMÍNIO
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir Simas", "simase@.com.br", "Vald@123", "Vald@123");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

		String msgSemDominio = driver.findElement(By.xpath("//p[text()='Por favor, insira um e-mail válido.']"))
				.getText();
		assertEquals("Por favor, insira um e-mail válido.", msgSemDominio);
	}

	@Test
	public void CadastroEmailSemExDominio() {
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir Simas", "simase@2eburguer", "Vald@123", "Vald@123");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

		String msgSemExDominio = driver.findElement(By.xpath("//p[text()='Por favor, insira um e-mail válido.']"))
				.getText();
		assertEquals("Por favor, insira um e-mail válido.", msgSemExDominio);
	}

	@Test
	public void CadastroEmailCadastrado() {
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir Simas", "lau@e2eburguer.com.br", "Vald@123", "Vald@123");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

	}

	@Test
	public void CadastroSenha7caracteres() {
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir Junior", "valdoir@e2eburguer.com.br", "Vald@12", "Vald@12");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

		String msgSenhaInvalida = driver.findElement(By.xpath(
				"//p[text()='A senha deve conter entre 8 e 12 caracteres, incluindo ao menos uma letra maiúscula, um número e um caractere especial.']"))
				.getText();
		assertEquals(
				"A senha deve conter entre 8 e 12 caracteres, incluindo ao menos uma letra maiúscula, um número e um caractere especial.",
				msgSenhaInvalida);
	}
	
	@Test
	public void CadastroSenha13caracteres() {
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir Junior", "valdoir@e2eburguer.com.br", "Vald@123@#$%&", "Vald@123@#$%&");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

		String msgSenhaInvalida = driver.findElement(By.xpath(
				"//p[text()='A senha deve conter entre 8 e 12 caracteres, incluindo ao menos uma letra maiúscula, um número e um caractere especial.']"))
				.getText();
		assertEquals(
				"A senha deve conter entre 8 e 12 caracteres, incluindo ao menos uma letra maiúscula, um número e um caractere especial.",
				msgSenhaInvalida);
	}
	
	@Test
	public void CadastroSenhaSemMaiuscula() {
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir Junior", "valdoir@e2eburguer.com.br", "vald@123", "vald@123");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

		String msgSenhaInvalida = driver.findElement(By.xpath(
				"//p[text()='A senha deve conter entre 8 e 12 caracteres, incluindo ao menos uma letra maiúscula, um número e um caractere especial.']"))
				.getText();
		assertEquals(
				"A senha deve conter entre 8 e 12 caracteres, incluindo ao menos uma letra maiúscula, um número e um caractere especial.",
				msgSenhaInvalida);
	}
	
	@Test
	public void CadastroSenhaSemNumero() {
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir Junior", "valdoir@e2eburguer.com.br", "vald@AAA", "vald@AAA");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

		String msgSenhaInvalida = driver.findElement(By.xpath(
				"//p[text()='A senha deve conter entre 8 e 12 caracteres, incluindo ao menos uma letra maiúscula, um número e um caractere especial.']"))
				.getText();
		assertEquals(
				"A senha deve conter entre 8 e 12 caracteres, incluindo ao menos uma letra maiúscula, um número e um caractere especial.",
				msgSenhaInvalida);
	}
	
	@Test
	public void CadastroSenhaSemCaractereEspecial() {
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir Junior", "valdoir@e2eburguer.com.br", "valdE123", "valdE123");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();

		String msgSenhaInvalida = driver.findElement(By.xpath(
				"//p[text()='A senha deve conter entre 8 e 12 caracteres, incluindo ao menos uma letra maiúscula, um número e um caractere especial.']"))
				.getText();
		assertEquals(
				"A senha deve conter entre 8 e 12 caracteres, incluindo ao menos uma letra maiúscula, um número e um caractere especial.",
				msgSenhaInvalida);
	}
	
	@Test
	public void CadastroConfirmSenhaErrada() {
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir Junior", "valdoir@e2eburguer.com.br", "vAld@123", "vAld@124");
		register.selectPerfilGestao();
		register.clicarBtnCadastrar();
		
		String msgConfSenhaErrada = driver.findElement(By.xpath("//p[text()='As senhas não coincidem.']")).getText();
		assertEquals("As senhas não coincidem.", msgConfSenhaErrada);
	}
	
	@Test
	public void CadastroNoSelectPerfil() {
		register.facaSeuCadastro();
		register.preencherCredenciais("Valdoir Junior", "valdoir@e2eburguer.com.br", "vAld@123", "vAld@123");
		//register.selectPerfilGestao();
		register.clicarBtnCadastrar();
		
		String msgErroPerfil = driver.findElement(By.xpath("//p[text()='Por favor, selecione o perfil.']")).getText();
		assertEquals("Por favor, selecione o perfil.", msgErroPerfil);
		}

}
