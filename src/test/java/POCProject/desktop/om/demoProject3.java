package POCProject.desktop.om;

import java.awt.AWTException;

import java.awt.Robot;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;


import org.apache.commons.math3.geometry.Point;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.winium.WiniumDriver;
import org.sikuli.hotkey.Keys;
import org.testng.Assert;

import com.sun.jna.platform.win32.WinDef.POINT;

import driverUtil.novaWin.NovaWinUtil;
import driverUtil.uiAutomationM.ByUtil;
import driverUtil.uiAutomationM.UIAutomationUtil;
import driverUtil.winApp.WinAppUtil;
import driverUtil.winium.WiniumUtil;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.windows.WindowsDriver;
import mmarquee.automation.AutomationException;
import mmarquee.automation.Element;
import mmarquee.automation.PropertyID;
import mmarquee.automation.controls.TextBox;

public class demoProject3 {
	
	
	UIAutomationUtil u;
	
	ByUtil printerText = ByUtil.automationId("PrinterOutput");
	ByUtil txtJournal = ByUtil.automationId("txtCode");
	ByUtil ventaTotalBy = ByUtil.automationId("txtTotal");
	ByUtil btnSubtotalizar = ByUtil.automationId("btnTotalizar");
	ByUtil btnTiempoAireNo = ByUtil.automationId("Btn2");
	ByUtil btnRedondeoNo = ByUtil.automationId("btnNo");
	ByUtil btnNoDeseoAcumularPuntos = ByUtil.name("NO DESEO ACUMULAR PUNTOS EN ESTA COMPRA");
	ByUtil btnVales = ByUtil.name("VALES");
	ByUtil txtAmountVales = ByUtil.automationId("TxbAmount");
	ByUtil btnRegresarVales = ByUtil.automationId("BtnAceptar");
	ByUtil btnRepetir = ByUtil.automationId("btnDuplicate");
    
    
    public demoProject3(UIAutomationUtil u) {
		this.u = u;
	}
    
    
    public boolean SubtotalizarVenta() throws AutomationException, Exception {

		u.hardWait(5);
		if (u.waitForElementExist(btnSubtotalizar, 30)) {

			u.click(btnSubtotalizar);
			u.hardWait(1);
			return true;
		}else {
			return false;
		}
	}
    
public void TiempoAireNO() throws Exception {
		
		if (u.waitForElementExist(btnTiempoAireNo, 5)) {
			u.click(btnTiempoAireNo);
		}//else {
			//Assert.fail("No se detectó el botón NO del Tiempo Aire");
		//}
	}
	
	public void RedondeoNO() throws AutomationException, Exception {
		
		if (u.waitForElementExist(btnRedondeoNo, 5)) {
			u.click(btnRedondeoNo);
		}
	}

	public void pressEnter() throws AWTException {
		
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
	    robot.keyRelease(KeyEvent.VK_ENTER);
	    u.hardWait(1);
	}
	
public String getTicketText() throws AutomationException, Exception{
	
		String text = u.getAttribute(printerText, PropertyID.LegacyIAccessibleValue);
        long startTime = System.currentTimeMillis();
        
        while (text.length()==0 && (System.currentTimeMillis()-startTime)<20000) {
        	text = u.getAttribute(printerText, PropertyID.LegacyIAccessibleValue);
        }
       
        if (text.length()==0) {
        	Assert.fail("No imprimió el ticket o tardó demasiado");
        }
       // testCase.addCodeEvidenceCurrentStep(text);
        return text;
	
	}
	
	public void IngresarMontoVales(String amount) throws AutomationException, Exception {
		if (u.waitForElementExist(txtAmountVales, 10)) {
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_BACK_SPACE);
		    robot.keyRelease(KeyEvent.VK_BACK_SPACE);
			u.sendKeys(txtAmountVales, amount);
		}else {
			Assert.fail("No apareció el campo de captura de monto de Vales");
		}
	}
	
	public void FinalizarVales() throws AutomationException, Exception {
		
		if (u.waitForElementExist(btnRegresarVales, 10)) {
			u.click(btnRegresarVales);
			u.hardWait(1);
		}else {
			Assert.fail("No se detectó el botón Regresar en la pantalla de Vales");
		}
	}
	
	public String obtenerSKUBD() throws Exception {
	    try {
	    	String sku = null;
	        String query = "SELECT TOP 1 SKU,NAME FROM ITEM\r\n"
	        		+ "WHERE ITEM_STATUS_CODE_ID = 33 \r\n"
	        		+ "AND ITEM_TYPE_CODE_ID = 30 \r\n"
	        		+ "AND NAME LIKE 'COCA-COLA%'";
	        
	        String urlPV10_212_XposStore = "jdbc:sqlserver://localhost:1433;databaseName=XposStore;encrypt=true;trustServerCertificate=true;loginTimeout=30;";
	        String userDB10_212 = "sa";
	        String passDB10_212 = "12345678";
	    ResultSet articulos = demoProject3.sqlExecute(query,urlPV10_212_XposStore, userDB10_212, passDB10_212);
	
	   // System.out.println("El Artículo encontrado para las Ventas es el siguiente: " + articulos.getString(1));
	   
	    	articulos.next();
	        sku = articulos.getString(1);
	        System.out.println("El Artículo encontrado para las Ventas es el siguiente: " + sku);
	    
	    return sku;
	} catch (Exception e) {
		throw new RuntimeException("Ocurrió un error al ejecutar la consulta o al procesar el Artículo.");
	    }
	}

	
	public String monto() throws Exception {

		try {
			String totalventa = null;
			
			String venta = null;
			if (u.waitForElementExist(ventaTotalBy, 15)) {
				
				venta = u.getAttribute(ventaTotalBy, PropertyID.Name);
				
			totalventa = venta.replaceAll("[$]", "");
			System.out.println("El total de la venta es: "+totalventa);
			} else {
			throw new Exception("No se encontro el texto del Monto a Pagar");
			}
			return totalventa;
		}catch(Exception e) {
	
		throw new Exception("Error: " + e.getMessage());
		}
	}

	/* 
	Metodo para no proceder con la ventana de acumulacion de puntos
 	@Variables btnNoDeseoAcumularPuntos
  	@autor
 	*/
	
	public boolean AfterSubtotalizar() throws AutomationException, Exception  {

		if (u.waitForElementExist(btnNoDeseoAcumularPuntos, 30)) {
			u.click(btnNoDeseoAcumularPuntos);
			return true;
		}else {
			return false;
	}}
	
	public void FormaPagoVales() throws AutomationException, Exception {
		
		if (u.waitForElementExist(btnVales, 5)) {
			u.highlight(btnVales, 2);
			u.click(btnVales);
			u.hardWait(1);
		
		}else {
			Assert.fail("No se detectó el botón para pago con Vales");
		}
	}
	
	public void pressEnterVales() throws Exception {
		
		if (u.waitForElementExist(txtAmountVales, 10)) {
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_ENTER);
		    robot.keyRelease(KeyEvent.VK_ENTER);
		}else {
			Assert.fail("No apareció la ventana de Vales");
		}
	}
    
public void TypeSkuToJournal(String Sku) throws Exception {
		
		if (u.waitForElementExist(txtJournal, 3)) {
			u.highlight(txtJournal, 2);
//			u.hardWait(3);
			u.click(txtJournal);
			u.hardWait(1);
			u.sendKeys(txtJournal, Sku);
		
			u.hardWait(3);
			
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_ENTER);
		    robot.keyRelease(KeyEvent.VK_ENTER);
			//driver.findElement(txtJournal).submit();
		}else {
			Assert.fail("No se detectó el campo para ingresar SKU");
		}	
	}

	
	public static ResultSet sqlExecute(String query, String bd, String user, String password) {
		try {
			//Crear conexión
			Connection conn = DriverManager.getConnection(bd, user, password);
			//Ejecutar consulta
			Statement statement = conn.createStatement();
			PreparedStatement preparedStatement = conn.prepareStatement(query);
			if(statement.execute(query)) {
				ResultSet res = preparedStatement.executeQuery();
				//conn.close();
				return res;
			}else {
				//conn.close();
				return null;
			}	
			}catch(Exception e) {
				System.out.println(e.getMessage());
				return null;
			}
	}
}
