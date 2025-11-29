package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class perfumepage {
	WebDriver driver;
	@FindBy(xpath ="/html/body/div[3]/div[1]/header/section/div[2]/div/div/div[4]/div[3]/ul/li[1]/a")
	WebDriver perlog;
	@FindBy(xpath ="/html/body/div[3]/main/section/div/div/div/div/div[1]/div[2]/form/div/div[1]/input")
	WebDriver peremail;
	@FindBy(xpath ="/html/body/div[3]/main/section/div/div/div/div/div[1]/div[2]/form/div/div[2]/input")
	WebDriver perpass;
}
