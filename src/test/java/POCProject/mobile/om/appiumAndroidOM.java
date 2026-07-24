package POCProject.mobile.om;

import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;

import core.TestCase;
import driverUtil.appium.AppiumUtil;
import driverUtil.appium.ImageAppiumUtil;
import io.appium.java_client.AppiumBy;

public class appiumAndroidOM {
	
	TestCase testCase;
	AppiumUtil u;
	ImageAppiumUtil ui;
	
	String imgPath;
	
	By crPlaza = By.xpath("//android.widget.EditText[@text=\"CR Plaza\"]");
	By crTienda = By.xpath("//android.widget.EditText[@text=\"CR Tienda\"]");
	By crPlazaEdit = By.xpath("//android.view.ViewGroup[@content-desc=\"CR Plaza\"]/android.view.ViewGroup/android.widget.EditText");
	By crTiendaEdit = By.xpath("//android.view.ViewGroup[@content-desc=\"CR Tienda\"]/android.view.ViewGroup/android.widget.EditText");
	By continuar = By.id("com.femco.oxxo.operaciones.aldia.qa:id/button-container");
	By continuar2 = AppiumBy.accessibilityId("Continuar");
	By iniciarSesion = AppiumBy.accessibilityId("Iniciar Sesión");
	By userName = By.xpath("//android.widget.EditText[@resource-id=\"custom-signInName\"]");
	By pin1(String num) { return By.xpath("//android.widget.Button[@resource-id=\"btn-"+num+"\"]");}
	By siguiente = By.xpath("//android.widget.Button[@resource-id=\"custom-signin\"]");
	
	String siguienteImageName = "siguiente5.png";
	String continuarImageName = "continuar.png";
	
	//By img = AppiumBy.image(null);

	public appiumAndroidOM(AppiumUtil u, TestCase testCase) throws Exception {
		this.u = u;
		this.ui = new ImageAppiumUtil(u);
		this.testCase = testCase;
		this.imgPath = ui.getImagePath();
	}
	
	public void clickSiguienteUsingImage() throws IOException {
		String fullImagePath = imgPath + siguienteImageName;
		double similar = 0.5;
		
		if(u.elementExists(ui.getBy(fullImagePath, similar), 10)) {
			u.click(ui.getBy(fullImagePath, similar));
		}
	}
	
	public void clickContinuarUsingImage() throws Exception {
		String fullImagePath = imgPath + continuarImageName;
		double similar = 0.5;
		
		if(u.elementExists(ui.getBy(fullImagePath, similar), 10)) {
			u.click(ui.getBy(fullImagePath, similar));
			u.hardWait(4);
			testCase.addScreenShotCurrentStep(u);
		}
	}
	
	
	public void clickSiguiente() throws Exception {
		u.click(siguiente);
		u.hardWait(3);
		testCase.addScreenShotCurrentStep(u);
		
	}
	
	public void typeUserName(String user) throws Exception {
		if(u.elementExists(userName, 10)) {
			u.sendKeys(userName, user);
			u.hardWait(3);
			testCase.addScreenShotCurrentStep(u);
		}
	}
	
	public void clickContinuar() throws Exception {
		if(u.elementExists(continuar2, 10)) {
			u.click(continuar2);
			u.hardWait(3);
			testCase.addScreenShotCurrentStep(u);
		}
	}
	
	public void clickIniciarSesion() throws Exception {
		if(u.elementExists(iniciarSesion, 10)) {
			u.click(iniciarSesion);
			u.hardWait(3);
			testCase.addScreenShotCurrentStep(u);
		}
	}
	
	public Boolean validateExistLogin() throws Exception {
		
		if(u.elementExists(crPlaza, 10)) {
			testCase.addScreenShotCurrentStep(u);
			return true;
		}else {
			testCase.addScreenShotCurrentStep(u);
			return false;
		}
	}
	
	public void clickCRPlaz() throws Exception {
		u.click(crPlaza);
		u.hardWait(1);
		testCase.addScreenShotCurrentStep(u);
	}
	
	public void typeCrPlaza(String cr) throws Exception {
		u.sendKeys(crPlazaEdit, cr);
		u.hardWait(1);
		testCase.addScreenShotCurrentStep(u);
	}
	
	public void clickCRTienda() throws Exception {
		u.click(crTienda);
		u.hardWait(1);
		testCase.addScreenShotCurrentStep(u);
	}
	
	public void typeCrTienda(String cr) throws Exception {
		u.sendKeys(crTiendaEdit, cr);
		u.hardWait(5);
		testCase.addScreenShotCurrentStep(u);
	}
	
	public void switchToWebView() throws Exception {
		Set<String> contextNames = u.getContextHandles();
		long startTime = System.currentTimeMillis();
		String cName="SingularFW";
		
		while(cName.contains("WEBVIEW") == false && cName.toLowerCase().contains("chrome") == false && System.currentTimeMillis()-startTime<20000) {
			contextNames = u.getContextHandles();
			for (String contextName : contextNames) {
		    	  cName = contextName;
		          if (contextName.contains("WEBVIEW") || contextName.toLowerCase().contains("chrome")) {
		        	  u.setContext(contextName);
		              break;
		          }
		      }
		}
		if(!cName.contains("WEBVIEW") || !cName.toLowerCase().contains("chrome") ) {
			throw new Exception("No se pudo realizar el switch al context de WEBVIEW");
		}
	}
	
	public void switchToNativeApp() throws Exception {
		Set<String> contextNames = u.getContextHandles();
		long startTime = System.currentTimeMillis();
		String cName="SingularFW";
		
		while(cName.contains("APP") == false && cName.toLowerCase().contains("native") == false && System.currentTimeMillis()-startTime<20000) {
			contextNames = u.getContextHandles();
			for (String contextName : contextNames) {
		    	  cName = contextName;
		          if (contextName.contains("APP") || contextName.toLowerCase().contains("native")) {
		        	  u.setContext(contextName);
		              break;
		          }
		      }
		}
		if(!cName.contains("APP") || !cName.toLowerCase().contains("native") ) {
			throw new Exception("No se pudo realizar el switch al context de NATIVE_APP");
		}
	}
	
	public void goToPackage(String name) throws Exception {
		u.activateApp(name,15);
	}
	
	public void goToWebPage(String url) throws Exception {
		this.goToPackage("com.android.chrome");
		this.switchToWebView();
		u.getDriver().get(url);
		u.hardWait(5);
		testCase.addScreenShotCurrentStep(u);
	}
	
	public void clickPIN(String pin) throws Exception {
		char[] listPin = pin.toCharArray();
		for(char c : listPin) {
			u.click(pin1(String.valueOf(c)));
			u.hardWait(1);
			testCase.addScreenShotCurrentStep(u);
		}
	}
}
