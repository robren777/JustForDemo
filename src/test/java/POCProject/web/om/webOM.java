package POCProject.web.om;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;

import core.TestCase;
import driverUtil.selenium.SeleniumUtil;

public class webOM {
	
	TestCase testCase;
	SeleniumUtil u;
	
	By searchZara = By.xpath("//button[@class='layout-actionable layout-ss26-desktop-action-assistant layout-desktop-search-assistant-action layout-desktop-search-assistant-action__assistant-action layout-header-desktop-action-search']");
	By preguntarAlgo = By.xpath("//textarea[@aria-label='Preguntar algo...']");
	By productsCatalog = By.cssSelector(".product-grid-product._product.product-grid-product--is-not-template.product-grid-product--ZOOM2-columns");
	By addToCart = By.xpath("//button[@data-qa-action='add-to-cart']");
	By valueCart = By.xpath("//ul[@class='size-selector-sizes']/li");
	
	public webOM(SeleniumUtil u, TestCase testCase) throws Exception {
		this.u = u;
		this.testCase = testCase;
	}
	
	public void checkPageIsReady(String url) throws Exception {
		u.get(url);
		u.waitForLoadPage();
		u.hardWait(2);
		testCase.addScreenShotCurrentStep();
	}
	
	public void clickBuscar() throws Exception {
		if(u.elementExists(searchZara, 10)) {
			u.highlight(searchZara, 2);
			u.click(searchZara);
			u.hardWait(2);
			testCase.addScreenShotCurrentStep();
		}
	}
	
	public void clickAndTypePreguntarAlgo(String product) throws Exception {
		if(u.elementExists(preguntarAlgo, 10)) {
			u.click(preguntarAlgo);
			u.hardWait(2);
			u.sendKeys(preguntarAlgo, product);
			u.hardWait(2);
			testCase.addScreenShotCurrentStep();
		}
	}
	
	public void pressEnter() throws Exception {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		u.hardWait(5);
		testCase.addScreenShotCurrentStep();
	}
	
	public void selectFirstProduct() throws Exception {
		u.highlight(u.findElements(productsCatalog).get(0), 2);
		u.findElements(productsCatalog).get(0).click();
		u.hardWait(5);
		testCase.addScreenShotCurrentStep();
	}

	public boolean addToCart() throws Exception {
		if(u.elementExists(addToCart, 10)) {
			u.click(addToCart);
			u.hardWait(3);
			testCase.addScreenShotCurrentStep();
			return true;
		}else {
			return false;
		}
	}
	
	public void selectSize() throws Exception {
		u.hardWait(3);
		u.highlight(u.findElements(valueCart).get(0), 2);
		u.findElements(valueCart).get(0).click();
		u.hardWait(5);
		testCase.addScreenShotCurrentStep();
	}
}
