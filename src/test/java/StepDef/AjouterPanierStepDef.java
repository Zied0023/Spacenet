package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.AjouterPanierPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AjouterPanierStepDef {
	@Given("utilisateur est sur la page produit")
	public void utilisateur_est_sur_la_page_produit() throws Exception {
		Config.driver = new ChromeDriver();
		Config.maximizeWindow();
		Config.driver.get(Utils.getProperty("pageProduitURL"));

	}
	@When("utilisateur clique sur Ajouter au panier & clique sur Passer à la caisse")
	public void utilisateur_clique_sur_ajouter_au_panier_clique_sur_passer_à_la_caisse() {
		AjouterPanierPage page = new AjouterPanierPage();
		page.cliquerPanier();

	}
	@Then("nom du produit est bien {string}")
	public void nom_du_produit_est_bien(String productName) {
		AjouterPanierPage page = new AjouterPanierPage();
		page.verifProductPanier(productName);

	}


}
