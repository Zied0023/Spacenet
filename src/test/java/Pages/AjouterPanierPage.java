package Pages;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class AjouterPanierPage {
	@FindBy(xpath = "/html/body/main/section/div[2]/div[1]/section/div[1]/div[2]/h1")
	WebElement pageTitle;
	
	@FindBy(xpath = "/html/body/main/section/div[2]/div[1]/section/div[1]/div[2]/div[5]/div[1]/form/div[2]/div[1]/div[2]/button")
	WebElement boutonPanier;
	
	@FindBy(xpath = "/html/body/div[15]/div/div/div[2]/div/div[2]/div/div/a")
	WebElement boutonCaisse;
	
	@FindBy(xpath = "/html/body/main/section/div[2]/div/section/div/div[1]/div[1]/div[2]/ul/li/div/div[2]/div[1]/a")
	WebElement titreProduit;
	
	public AjouterPanierPage() {
		PageFactory.initElements(Config.driver, this);
	}
	
	public void cliquerPanier() {
		boutonPanier.click();
		Config.attente(10);
		boutonCaisse.click();
		
	}
	public void verifProductPanier(String productTitle) {
		
		Assert.assertEquals(productTitle.toLowerCase(), titreProduit.getText().toLowerCase());
		Config.fermernaviguateur();
		
	}

}
