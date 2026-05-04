package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.SetUpGamingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SetUpGamingStepDef {
	
	@Given("utilisateur est sur la page Setup Gaming")
	public void utilisateur_est_sur_la_page_setup_gaming() throws Exception {
		Config.driver = new ChromeDriver();
		Config.maximizeWindow();
		Config.driver.get(Utils.getProperty("setupGamingURL"));


	}
	@When("utilisateur clique sur le produit {string}")
	public void utilisateur_clique_sur_le_produit(String pageName) {
		SetUpGamingPage page = new SetUpGamingPage();
		page.clickProduct(pageName);


	}
	@Then("utilisateur sur page {string}")
	public void utilisateur_sur_page(String titrePage) {
		SetUpGamingPage page = new SetUpGamingPage();
		page.verifProduct(titrePage);
		Config.fermernaviguateur();


	}



}
