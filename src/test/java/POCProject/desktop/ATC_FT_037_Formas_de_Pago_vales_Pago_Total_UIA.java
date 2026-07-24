package POCProject.desktop;

import org.testng.annotations.Test;

import POCProject.desktop.om.demoProject3;
import autoitx4java.AutoItX;
import core.CoreExecution;
import core.EvidenceReport;
import driverUtil.winium.WiniumUtil;
import utils.sql.SqlResultSet;
import utils.sql.SqlUtil;
import driverUtil.autoit.AutoitUtil;
import driverUtil.novaWin.NovaWinUtil;
import driverUtil.selenium.ActionsUtil;
import driverUtil.selenium.SeleniumUtil;
import driverUtil.sikulix.SikulixUtil;
import driverUtil.uiAutomationM.UIAutomationUtil;
import driverUtil.winApp.WinAppUtil;

import java.io.IOException;
import java.lang.reflect.Method;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Set;

import org.openqa.selenium.By;
import org.sikuli.script.Pattern;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class ATC_FT_037_Formas_de_Pago_vales_Pago_Total_UIA extends CoreExecution {
	
  @Test(dataProvider = "data-source")
  public void ATC_FT_037_Formas_de_Pago_vales_Pago_Total_UIA_test(HashMap <String, String> data) throws Exception  {
	  

	  UIAutomationUtil u = new UIAutomationUtil("C:/XPOS/Xpos.exe","Xpos.exe","Xpos");
		demoProject3 vt = new demoProject3(u);
		
		String SKU = vt.obtenerSKUBD();
		
		AutoitUtil au = new AutoitUtil();
		au.accessToMethods().winActivate("Xpos");
		
	  newStep("Ingresar a punto de venta Xpos. Se mostrará pantalla de Ventas");
		testCase.addScreenShotCurrentStep();
		
		newStep("Realizamos la venta de cualquier artículo, presionamos el botón aceptar, deberá mostrarse la descripción, la cantidad y el Total.");
		
		 String urlPV10_212_XposStore = "jdbc:sqlserver://localhost:1433;databaseName=XposStore;encrypt=true;trustServerCertificate=true";
		 String userDB10_212 = "sa";
		 String passDB10_212 = "12345678";
		   
		 
		 String query = "SELECT TOP 1 SKU,NAME FROM ITEM\r\n"
	        		+ "WHERE ITEM_STATUS_CODE_ID = 33 \r\n"
	        		+ "AND ITEM_TYPE_CODE_ID = 30 \r\n"
	        		+ "AND NAME LIKE 'COCA-COLA%'";
		 
		 SqlUtil sq = new SqlUtil(urlPV10_212_XposStore,userDB10_212,passDB10_212);
		 
		 SqlResultSet res = sq.executeQuery(query);
		   
  
		 testCase.addTextCurrentStep("El artículo extraido de BD es:");
		 testCase.addQueryTableCurrentStep(res);
		
		vt.TypeSkuToJournal(SKU);
		testCase.addScreenShotCurrentStep();
		
		String monto = vt.monto();
		newStep("Subtotalizamos, se muestra la ventana Confirmación con la leyenda ¿Desea Tiempo Aire?, elegir la opción NO.");
		vt.SubtotalizarVenta();
		testCase.addScreenShotCurrentStep();
		vt.TiempoAireNO();
		vt.AfterSubtotalizar();
		vt.RedondeoNO();
		
		newStep("Elegimos la forma de pago Vales, Se muestre la ventana de 'Vales', listando los vales con los que es posible pagar.");
		vt.FormaPagoVales();
		testCase.addScreenShotCurrentStep();
		
		newStep("Seleccionar alguno de los Vales, y dar Clic en 'Enter'. Se habilitará el campo Importe para ingresar el monto del vale.");
		vt.pressEnterVales();
		testCase.addScreenShotCurrentStep();
		
		newStep("Ingresamos la cantidad del vale, y presionamos el botón 'Enter'.");
		vt.IngresarMontoVales(monto);
		vt.pressEnter();
		testCase.addScreenShotCurrentStep();
		
		newStep("Seleccionar opción de Regresar. Se genera Ticket de Venta.");
		vt.FinalizarVales();
		testCase.addScreenShotCurrentStep();
		testCase.addTextCurrentStep("Ticket de venta:");
		testCase.addTextCurrentStep(vt.getTicketText());
	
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
		return "Realizar venta de un artículo en XPOS pagando con vales";
	}
	
	@Override
	public String setTestPreRequisites() {
		return "1. punto de venta ambientado\n"
			+ "2. Forma de pago vales activa\n"
			+ "3. UserManager configurado a QA\n"
			+ "4. AP19 encendido";
	}
	
}





