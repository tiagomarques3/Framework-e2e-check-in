package e2e.burguer.elementos;

import org.openqa.selenium.By;

public class Elementos {

	
	public By email = By.xpath("//input[@id='email']");
	public By senha = By.xpath("//input[@id='password']");
	public By btnAcessar = By.xpath("//button[@class='styles_button__JXDuS']");
	
	//CADASTRO
	public By btnFacaSeuCadastro = By.xpath("//a[text()='Não possui uma conta? Faça seu Cadastro!']");
	public By digiteNome = By.xpath("//input[@id='signup-name']");
	public By digiteEmail = By.xpath("//input[@id = 'signup-email']");
	public By digiteSenha = By.xpath("//input[@id='signup-password']");
	public By confirmSenha = By.xpath("//input[@id='signup-confirm-password']");
	public By checkBoxGestao = By.xpath("//input[@id='profile-gestao']");
	public By checkBoxSalao = By.xpath("//input[@id='profile-salao']");
	public By btnCadastrar = By.xpath("//button[@class='styles_button__JXDuS']");
	
	//CADASTRAR CATEGORIA
	public By menuCadastrarCategoria = By.xpath("//a[text()='Cadastrar Categoria']");
	public By nomeDaCategoria = By.xpath("//input[@placeholder ='Digite o nome da categoria']");
	public By btnCadastrarCategoria  = By.xpath("//button[@class='styles_buttonAdd__75efq']");
}
