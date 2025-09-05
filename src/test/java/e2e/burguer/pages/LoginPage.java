package e2e.burguer.pages;

import org.openqa.selenium.WebDriver;

import e2e.burguer.elementos.Elementos;
import e2e.burguer.metodos.Metodos;

public class LoginPage {

	private WebDriver driver;
	private Metodos metodo;
	private Elementos el = new Elementos();

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.metodo = new Metodos(driver);

	}

	public void inserirCredenciais(String email, String senha) {
		metodo.inserirCredencicais(el.email, email);
		metodo.inserirCredencicais(el.senha, senha);

	}

	public void clicarBtnAcessar() {
		metodo.clicar(el.btnAcessar);
	}

	public void validarPaginaLogado() {

	}
}
