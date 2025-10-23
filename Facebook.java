package website_launching;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver drive=new ChromeDriver();
drive.manage().window().maximize();
drive.get("https://www.facebook.com/");
	}

}
