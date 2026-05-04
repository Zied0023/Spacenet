package Pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class SetUpGamingPage {
	@FindBy(xpath = "/html/body/main/section/div[4]/div/div[2]/section/section/div[3]/div/div/div[1]/div/div/div/div[2]/h2/a")
	List<WebElement> products;
					
	@FindBy(xpath = "/html/body/main/section/div[2]/div[1]/section/div[1]/div[2]/h1")
	WebElement verif;
	
	
	public SetUpGamingPage() {
		PageFactory.initElements(Config.driver, this);
	}
	
	public void clickProduct(String productTitle) {
		try {
		for (WebElement product:products) {
			if (product.getText().contains(productTitle)) {
			
				product.click();
						
				
				}
			}
		}
		
		catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	public void verifProduct(String productTitle) {
	
		Assert.assertEquals(productTitle.toLowerCase(), verif.getText().toLowerCase());
		Config.fermernaviguateur();
		
	}
	

}
