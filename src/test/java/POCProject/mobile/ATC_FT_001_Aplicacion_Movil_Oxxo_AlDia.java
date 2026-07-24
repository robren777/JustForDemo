package POCProject.mobile;

import org.testng.annotations.Test;

import POCProject.mobile.om.appiumAndroidOM;
import core.CoreExecution;
import io.appium.java_client.android.options.UiAutomator2Options;
import utils.password.PasswordUtil;
import driverUtil.appium.AppiumUtil;

import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ATC_FT_001_Aplicacion_Movil_Oxxo_AlDia extends CoreExecution {
	
  @Test(dataProvider = "data-source")
  public void ATC_FT_001_Aplicacion_Movil_Oxxo_AlDia_test(HashMap <String, String> data) throws Exception  {
	  
	  //Variables extraidas de Data Provider
	  String crPlaza = data.get("crPlaza");
	  String crTienda = data.get("crTienda");
	  String user = data.get("user");
	  String pass = PasswordUtil.decryptPassword(data.get("ePass"));
	  
	  List<String> chromeArgs = new ArrayList<>();
	  chromeArgs.add("--disable-infobars");
	  chromeArgs.add("--disable-save-password-bubble");
	  chromeArgs.add("--incognito");
	  
	  Map<String, Object> map = new HashMap<>();
	  
	  map.put("androidPackage", "com.android.chrome");
	  map.put("args",chromeArgs);
	  
	  //inicializacion de Utilerias
	  UiAutomator2Options options = new UiAutomator2Options()
	  .setPlatformVersion("12")
	  .setDeviceName("M2010J19SL")
	  .setAppPackage("com.femco.oxxo.operaciones.aldia.qa")
	  .setUdid("495d84f70621")
	  .setAppActivity("com.femco.oxxo.operaciones.aldia.MainActivity")
	  .setChromeOptions(map);
	// .noReset();

	  AppiumUtil u = new AppiumUtil(options,true,true);
	  appiumAndroidOM om = new appiumAndroidOM(u,testCase);
	  
	  //TestCase Start Execution
	  newStep("Entrar a la aplicación Oxxo al día");
	  assertTrue(om.validateExistLogin(),"no se encontró el elemento inicial de login");
	  	  
	  newStep("Abrir navegador de Chrome mobile y entrar a la página oxxo.com");
	  om.goToWebPage("https://www.oxxo.com");
	  	 	  
	  newStep("Dar click en el campo CR Plaza");
	  om.switchToNativeApp();
	  om.goToPackage("com.femco.oxxo.operaciones.aldia.qa");
	  om.clickCRPlaz();
	  
	  newStep("Escribir el CR de la Plaza " + crPlaza);
	  om.typeCrPlaza(crPlaza);
	  
	  newStep("Dar click en el campo CR Tienda");
	  om.clickCRTienda();
	  
	  newStep("Escribir el CR de la Tienda " + crTienda);
	  om.typeCrTienda(crTienda);
	  
	  newStep("Dar click en botón Continuar");
	  //om.clickContinuar();
	  om.clickContinuarUsingImage();
	  
	  newStep("Dar click en botón Iniciar Sesión");
	  om.clickIniciarSesion();
	  
	  newStep("Ingresar el Numero de Empleado " + user);
	  om.typeUserName(user);
	  
	  newStep("Teclear el PIN");
	  om.clickPIN(pass);
	  
	  newStep("Click en botón Siguiente");
	  om.clickSiguiente();
	  //TestCase End Execution
  }
  

	@Override
	public String setTestProjectName() {
	   return "Proyecto Demo Framework Automatización";
	}  
	  
	@Override
	public String setTestDesigner() {
		return "Roberto Daniel Rentería Escamilla";
	}
	
	@Override
	public String setTestDescription() {
		return "Entrar a aplicacion oxxo al dia y escribir CR y Plaza Tienda";
	}
	
	@Override
	public String setTestPreRequisites() {
		return "1. Usuario y contraseña de app Oxxo al dia\n"
			+ "2. Red VPN Activa\n"
			+ "3. UserManager configurado a QA\n"
			+ "4. Preinventarios encendido desde BD";
	}
	
}