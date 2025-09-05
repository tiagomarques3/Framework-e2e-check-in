package e2e.burguer.pages;

import org.openqa.selenium.WebDriver;

import e2e.burguer.elementos.Elementos;
import e2e.burguer.metodos.Metodos;

public class CadastroPage {
	
	private WebDriver driver;
	private Metodos metodo;
	private Elementos el = new Elementos();
	
	public CadastroPage(WebDriver driver){
		this.driver = driver;
		this.metodo = new Metodos(driver);
	}
	
	public void facaSeuCadastro() {
		metodo.clicar(el.btnFacaSeuCadastro);
	}
	
	public void preencherCredenciais(String nome, String email, String senha, String confirmaSenha) {
		metodo.inserirCredencicais(el.digiteNome, nome);
		 metodo.inserirCredencicais(el.digiteEmail, email);
		 metodo.inserirCredencicais(el.digiteSenha, senha);
		 metodo.inserirCredencicais(el.confirmSenha, confirmaSenha);
	}
	
	public void selectPerfilGestao() {
		metodo.clicar(el.checkBoxGestao);
	}
	
	public void selectPerfilSalao() {
		metodo.clicar(el.checkBoxSalao);
	}
	
	public void clicarBtnCadastrar() {
		metodo.clicar(el.btnCadastrar);
	}

}
