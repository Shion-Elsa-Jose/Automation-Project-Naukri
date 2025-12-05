package pagepkg;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NaukriPage {
WebDriver driver;
@FindBy(id="name")
WebElement fullname;

@FindBy(id="email")
WebElement emailid;

@FindBy(id="password")
WebElement pass;

@FindBy(id="mobile")
WebElement number;

@FindBy(xpath="//*[@id=\"root\"]/div/div/div[2]/div/div/div[1]/form/div[2]/div[4]/div[2]/div[1]/div[2]/p")
WebElement work;

@FindBy(xpath="//*[@id=\"root\"]/div/div/div[2]/div/div/div[1]/form/div[2]/div[5]/div[1]/div[1]/button")
WebElement upload;

@FindBy(xpath="//*[@id=\"root\"]/div/header/div/a/img")
WebElement logo;

public NaukriPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
	
}
public void setvalues(String name,String email,String mobile,String password) {
	fullname.sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
    emailid.sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
    pass.sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
    number.sendKeys(Keys.CONTROL + "a", Keys.BACK_SPACE);
	
	fullname.sendKeys(name);
	emailid.sendKeys(email);
	pass.sendKeys(password);
	number.sendKeys(mobile);
	
	
}
public void login() {
	work.click();

}

public void fileupload() {
	upload.click();
}

public boolean islogodisplayed() {
	return logo.isDisplayed();
}
public String getTitle() {
    return driver.getTitle();
}
}
