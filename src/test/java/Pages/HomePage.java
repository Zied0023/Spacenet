package Pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class HomePage {
	@FindBy(id = "spverticalmenu_1")
	WebElement categorie;
	
	@FindBy(xpath = "/html/body/main/header/div[2]/div/div[2]/div/div/div[1]/div/nav/div[2]/ul/li/a")
	List<WebElement> menus;
					
	@FindBy(xpath = "/html/body/main/header/div[2]/div/div[2]/div/div/div[1]/div/nav/div[2]/ul/li[2]/div/ul/li[1]/div/ul/li/a/span")
	List<WebElement> submenus;
	
	@FindBy(xpath = "/html/body/main/section/div[4]/div/div[2]/section/h1")
	WebElement verif;
	
	public HomePage() {
		PageFactory.initElements(Config.driver, this);
	}
	
	public void clickOnMenu(String menuTitle, String submenuTitle) {
		Actions actions = new Actions(Config.driver);
		actions.moveToElement(categorie).perform();
		
		try {
			for (WebElement menu:menus) {
				if (menu.getText().contains(menuTitle)) {
					actions.moveToElement(menu).perform();
					for (WebElement submenu:submenus) {
						if(submenu.getText().contains(submenuTitle)){
							submenu.click();
							
						}
					}
				}
			}
			}catch (Exception e) {
				// TODO: handle exception
			}
		
	}
	
	public void verifMenu(String submenuTitle) {
		Assert.assertEquals(submenuTitle, verif.getText());
		
	}
	
	
}
