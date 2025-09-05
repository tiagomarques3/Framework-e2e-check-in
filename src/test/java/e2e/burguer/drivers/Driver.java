package e2e.burguer.drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Driver {

	public static WebDriver criarDriver() {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://e2eburguer.netlify.app/");
		return driver;
	}

}
