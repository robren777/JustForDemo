package POCProject.web;

import org.testng.annotations.Test;


import POCProject.web.om.webOM;
import core.CoreExecution;
import driverUtil.selenium.SeleniumUtil;
import driverUtil.selenium.WebDriverUtil;

import static org.testng.Assert.assertTrue;

import java.util.HashMap;

public class ATC_FT_001_Portal_Web_Selling extends CoreExecution {
	
  @Test(dataProvider = "data-source")
  public void ATC_FT_001_Portal_Web_Selling_test(HashMap <String, String> data) throws Exception  {
	  
	  //Variables extraidas de Data Provider
	  String urlZara = data.get("url");
	  String product = data.get("product");
	  
	  //inicializacion de Utilerias 
	  SeleniumUtil u = new SeleniumUtil(new WebDriverUtil().chromeDriver());
	  webOM om = new webOM(u,testCase);
	  	  
	  //TestCase Start Execution
	  newStep("Entrar a la pagina: " + urlZara);
	  om.checkPageIsReady(urlZara);
	  
	  newStep("Click en botón Buscar");
	  om.clickBuscar();
	  
	  newStep("Escribir la búsqueda del producto '" + product + "' y presionar Enter");
	  om.clickAndTypePreguntarAlgo(product);
	  om.pressEnter();
	  
	  newStep("Seleccionar el primer producto del resultado de la búsqueda");
	  om.selectFirstProduct();
	  
	  newStep("Dar click en boton AÑADIR");
	  assertTrue(om.addToCart(),"No se detecto el boton AÑADIR");
	  
	  newStep("Seleccionar una talla para agregar al carrito de compras");
	  om.selectSize();
	  //TestCase End Execution
  }
  

	@Override
	public String setTestProjectName() {
	   return "Proyecto Demo Framework Automatización";
	}  
	  
	@Override
	public String setTestDesigner() {
		return "GTIM Automation Team";
	}
	
	@Override
	public String setTestDescription() {
		return "Entrar a la página web de Zara MX y buscar un producto";
	}
	
	@Override
	public String setTestPreRequisites() {
		return "N/A";
	}
	
}