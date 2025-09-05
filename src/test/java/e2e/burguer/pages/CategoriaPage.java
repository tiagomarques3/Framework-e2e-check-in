package e2e.burguer.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import e2e.burguer.elementos.Elementos;
import e2e.burguer.metodos.Metodos;

public class CategoriaPage {

	private WebDriver driver;
	private Metodos metodo;
	private Elementos el = new Elementos();

	public CategoriaPage(WebDriver driver) {
		this.driver = driver;
		this.metodo = new Metodos(driver);
	}

	public void menuCadastrarCategoria() {
		metodo.clicar(el.menuCadastrarCategoria);

	}

	public void digitarCategoria(String nome) {
		metodo.esperarElemento(el.nomeDaCategoria);
		metodo.inserirCredencicais(el.nomeDaCategoria, nome);
	}

	public void btnCadastrarCategora() {
		metodo.clicar(el.btnCadastrarCategoria);
	}

	public void esperarElemento(By menuCadastrarCategoria) {
		metodo.esperarElemento(el.menuCadastrarCategoria);
	}

}
