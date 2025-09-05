package e2e.burguer.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import e2e.burguer.drivers.Driver;
import e2e.burguer.elementos.Elementos;
import e2e.burguer.pages.CategoriaPage;
import e2e.burguer.pages.LoginPage;

public class CategoriaTest {

	private WebDriver driver;
	private CategoriaPage category;
	private LoginPage login;
	private Elementos el = new Elementos();

	@BeforeEach
	public void setup() {
		driver = Driver.criarDriver();
		category = new CategoriaPage(driver);
		login = new LoginPage(driver);

		login.inserirCredenciais("gestao@e2eburguer.com.br", "Teste@123!");
		login.clicarBtnAcessar();
		category.esperarElemento(el.nomeDaCategoria);
	}

	@Test
	public void cadastrarCategoriaSucesso() {
		category.menuCadastrarCategoria();
		category.digitarCategoria("Água Mineral");
		category.btnCadastrarCategora();
	}

	@Test
	public void cadastrarCategoriaBranco() {
		category.menuCadastrarCategoria();
		category.digitarCategoria("");
		category.btnCadastrarCategora();

		String required = driver.findElement(By.xpath("//input[@placeholder ='Digite o nome da categoria']"))
				.getAttribute("required");
		assertNotNull(required);

	}

	@Test
	public void cadastrarCategoriaJaCadastrada() { // BUG - ERRO INTERNO NO SERVIDOR
		category.menuCadastrarCategoria();
		category.digitarCategoria("Água Mineral");
		category.btnCadastrarCategora();

	}

}
