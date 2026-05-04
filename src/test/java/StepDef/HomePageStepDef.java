package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDef {
	
	@Given("utilisateur sur Home Page")
	public void utilisateur_sur_home_page() throws Exception {
		Config.driver = new ChromeDriver();
		Config.maximizeWindow();
		Config.driver.get(Utils.getProperty("homeSpacenetURL"));
	   
	}
	
	@When("utilisateur survole menu {string} & clique sur soumenu {string}")
	public void utilisateur_survole_menu_clique_sur_soumenu(String menuName, String sousmenuName) {
		HomePage page = new HomePage();
		page.clickOnMenu(menuName, sousmenuName);
	}
	
	
	
	
	
	
	@Then("utilisateur est sur la page {string}")
	public void utilisateur_est_sur_la_page(String titrePage) {
		HomePage page = new HomePage();
		page.verifMenu(titrePage);
		Config.fermernaviguateur();


	}

}
