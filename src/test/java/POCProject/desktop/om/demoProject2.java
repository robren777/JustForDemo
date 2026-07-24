package POCProject.desktop.om;

import java.awt.AWTException;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.winium.WiniumDriver;
import org.sikuli.hotkey.Keys;
import org.testng.Assert;

import driverUtil.novaWin.NovaWinUtil;
import driverUtil.winApp.WinAppUtil;
import driverUtil.winium.WiniumUtil;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.windows.WindowsDriver;

public class demoProject2 {
	
	
	//NovaWinUtil u;
	WinAppUtil u;
	WindowsDriver driver;
	
	By printerText = AppiumBy.accessibilityId("PrinterOutput");
	
	By txtJournal = AppiumBy.xpath("//*[@AutomationId='txtCode' and @ClassName='TextBox' and @IsEnabled='True']");
	By btnSubtotalizar = AppiumBy.accessibilityId("btnTotalizar");
	By btnTiempoAireNo = AppiumBy.xpath("//*[@ClassName = 'Button' and @AutomationId = 'Btn2']");
	By btnRedondeoNo = AppiumBy.xpath("//*[@ClassName = 'Button' and @AutomationId = 'btnNo']");
	By btnNoDeseoAcumularPuntos = AppiumBy.xpath("//*[@AutomationId='btnExit' and @ClassName='Button' and @Name='NO DESEO ACUMULAR PUNTOS EN ESTA COMPRA']");
	By btnVales = AppiumBy.name("VALES");
	By txtAmountVales = AppiumBy.accessibilityId("TxbAmount");
	By btnRegresarVales = AppiumBy.accessibilityId("BtnAceptar");
	
	By btnFinancieros = AppiumBy.name("Financieros");
	By btnRetiroEfectivo = AppiumBy.xpath("//*[@ClassName = 'Button' and @AutomationId = 'btnMenu']");
	By btnRetiroEfectivotxt = AppiumBy.xpath("//*[@ClassName='TextBlock']");
	
	By btnPagoExacto = AppiumBy.accessibilityId("btn1"); //esta es la declaracion de la variable
	
	By lblRetiroEfectivoOp = AppiumBy.name("Retiro de Efectivo");
	By lblAccesoAsesor = AppiumBy.name("Acceso: asesor");
	By lblComsionXconsulta = AppiumBy.name("1 x $17.00");
	By lblPrecioSkyCero = AppiumBy.name("1 x $100.00");
	By txtBoxMontoRetiro = AppiumBy.accessibilityId("txtAmount");
	By lblRetiroOp = AppiumBy.name("Realiza Retiro");
	By lblRetiroAviso = AppiumBy.name("Favor de realizar el retiro");
	By lblNoAlcohol = AppiumBy.name("No vendas alcohol a menores de edad. Solicita identificacion oficial");
	By lblPayDolar = AppiumBy.name("¿Pagar con Dolares?");
	By btnYes = AppiumBy.accessibilityId("btnYes");
	By lblEliminarServicio = AppiumBy.name("¿Desea eliminar un servicio?");
	By btnSiEliminar = AppiumBy.xpath("//*[@Name = 'Sí' and @AutomationId = 'Btn1']");
	By txtCode = AppiumBy.xpath("//*[@AutomationId='txtCode' and @IsEnabled='True' and @ClassName='TextBox']");
	
	By btnNoDeseoAcumularPuntosv296 = AppiumBy.accessibilityId("btnAbandom");
	
	By lblConfirmarRetiroOperativo = AppiumBy.name("Confirmar...");
	By txtBuscarServicios = AppiumBy.xpath("//*[@Name='Buscar' and @ClassName='TextBlock']");
	By txtBuscarServiciosNew = AppiumBy.accessibilityId("searchBarFoodDrink");
	By btnMenuSKY = AppiumBy.accessibilityId("btnMenu");
	By btnAceptarCajeros = AppiumBy.name("Aceptar");
	By txtPassCajero = AppiumBy.accessibilityId("pwdConfirm");
	By btnDesc = AppiumBy.xpath("//*[@AutomationId='btnSearchByDescription' and @IsEnabled='True']");

	By btnSiConsultar = AppiumBy.name("SI");

	By btnOpciones = AppiumBy.accessibilityId("btnOptions");
	By btnCerrarSesion =  AppiumBy.xpath("//*[@ClassName = 'Button' and @AutomationId='btnMenu' and @Text = 'Cerrar Sesión']"); //AppiumBy.accessibilityId("btnImage");
	By btnLiderAsesor = AppiumBy.name("Lider / Asesor");
	By btnDevolucion = AppiumBy.accessibilityId("btnDevolucionArticulos");
	By lblAsesor = AppiumBy.name("Le atiende: Asesor Oxxo");
	By btnAceptar = AppiumBy.name("Aceptar");
	By lblTerminaDevolucion = AppiumBy.name("Desea terminar la Devolución?");
	By btnSi = AppiumBy.accessibilityId("Btn2");
	By tboxFolio = AppiumBy.className("TJvEdit");
	By frmLinea = AppiumBy.name("Pago de Servicios en Línea");
	By listJournal = AppiumBy.accessibilityId("lvTransactionJournalPromotionInfoList");
	By Journal = AppiumBy.className("ListBoxItem");
	By btnServicios = AppiumBy.accessibilityId("btnServices");
	By btnSkyLinea = AppiumBy.accessibilityId("btnImage");
	By btnProcesar = AppiumBy.name("Procesar");
	By btnConsulta = AppiumBy.name("Consulta");
	By tboxMontoSky = AppiumBy.className("TJvValidateEdit");
	By btnSiRetiroOp = AppiumBy.accessibilityId("btnAta");
	By lblPlataformaNoDisponible = AppiumBy.name("Plataforma no disponible, vuelva a intentarlo.");
	By btnPagoEfectivo = AppiumBy.xpath("//*[@AutomationId='btn1' and @ClassName='Button' and @IsEnabled='True']");
	By boxRedondeo = AppiumBy.xpath("//*[@ClassName='TextBlock' and @Name= '¿ Quiere ayudar redondeando ?'and @IsEnabled='True']");
	By btnNoRedondeo = AppiumBy.xpath("//*[@AutomationId='btnNo' and @ClassName='Button' and @IsEnabled='True']");
	By noAcumularPuntos = AppiumBy.name("NO DESEO ACUMULAR PUNTOS EN ESTA COMPRA");
	By itemListView = AppiumBy.accessibilityId("lvTransactionJournalLine");
	By itemListValue = AppiumBy.xpath("//*[@Name='Oxxo.Xpos.Modules.Sale.Presentation.Model.TxnJournalLine' and @ClassName='ListBoxItem']");
	By txtItemJournalList = AppiumBy.className("TextBlock");
	By txtMontos = AppiumBy.className("TJvValidateEdit");
    By lblError = AppiumBy.xpath("//*[@AutomationId='ExceptionTitle' and @Name='Error']");
    By btnAceptarError = AppiumBy.name("Aceptar");
    By txtUserName = AppiumBy.accessibilityId("txtUserName");
    By ventaTotalBy = AppiumBy.accessibilityId("txtTotal");
    By avisofalla = AppiumBy.className("PopUpMessageWindow");
    By AceptarUNF = AppiumBy.name("Aceptar");
    By avisoDelphi = AppiumBy.className("TFrmAviso");
	By aceptardelphi = AppiumBy.className("TAdvSmoothButton");
	By msjAvisoBy = AppiumBy.className("TextBlock");
	By btnAceptarMsg = AppiumBy.accessibilityId("acceptButton");
	By aviso = AppiumBy.className("PopUpMessageWindow");
	By listaCajeros 	= AppiumBy.name("Oxxo.Xpos.Commons.Security.DTO.Info.OperatorInfo");
	By txtCajerosName 	= AppiumBy.className("TextBlock");
	By btnAcceptCashier = AppiumBy.name("Aceptar");
	By confirmpass 		= AppiumBy.className("ConfirmPasswordView");
	By btnCancelar = AppiumBy.xpath("//*[@Name='Cancelar' and @IsEnabled='True']");
	By btnAceptarAlertaFinDia = AppiumBy.xpath("//*[@Name='Aceptar' and @IsEnabled='True']");
	By btnOK = AppiumBy.xpath("//*[@AutomationId='btnOK' and @Name='OK' and @IsEnabled='True']");
	By ServicioPanel = AppiumBy.className("TXiPanel");
    By btnAceptarFallaSky = AppiumBy.className("TAdvSmoothButton");
    By pagomixto_btn = AppiumBy.accessibilityId("A01");
    
    
    public demoProject2(WinAppUtil u) {
		this.u = u;
		this.driver = u.getDriver();
	}
    
    public boolean SubtotalizarVenta() throws InterruptedException {

		Thread.sleep(5000);
		if (u.elementExists(btnSubtotalizar, 30)) {

			driver.findElement(btnSubtotalizar).click();
			return true;
		}else {
			return false;
		}
	}
    
public void TiempoAireNO() throws InterruptedException {
		
		if (u.elementExists(btnTiempoAireNo, 5)) {
			driver.findElement(btnTiempoAireNo).click();
		}//else {
			//Assert.fail("No se detectó el botón NO del Tiempo Aire");
		//}
	}
	
	public void RedondeoNO() throws InterruptedException {
		
		if (u.elementExists(btnRedondeoNo, 5)) {
			driver.findElement(btnRedondeoNo).click();
		}
	}

	public void pressEnter() throws AWTException {
		
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
	    robot.keyRelease(KeyEvent.VK_ENTER);
	}
	
public String getTicketText(){
		
        String text = driver.findElement(printerText).getText();
        long startTime = System.currentTimeMillis();
        
        while (text.length()==0 && (System.currentTimeMillis()-startTime)<20000) {
        	text = driver.findElement(printerText).getText();
        }
       
        if (text.length()==0) {
        	Assert.fail("No imprimió el ticket o tardó demasiado");
        }
       // testCase.addCodeEvidenceCurrentStep(text);
        return text;
	}
	
	public void IngresarMontoVales(String amount) throws AWTException {
		if (u.elementExists(txtAmountVales, 10)) {
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_BACK_SPACE);
		    robot.keyRelease(KeyEvent.VK_BACK_SPACE);
			driver.findElement(txtAmountVales).sendKeys(amount);
		}else {
			Assert.fail("No apareció el campo de captura de monto de Vales");
		}
	}
	
	public void FinalizarVales() throws InterruptedException {
		
		if (u.elementExists(btnRegresarVales, 10)) {
			driver.findElement(btnRegresarVales).click();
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
	    ResultSet articulos = demoProject2.sqlExecute(query,urlPV10_212_XposStore, userDB10_212, passDB10_212);
	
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
			if (u.elementExists(ventaTotalBy, 15)) {
			WebElement ventaTotal = u.getDriver().findElement(ventaTotalBy);
			venta = ventaTotal.getAttribute("Name");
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
	
	public boolean AfterSubtotalizar()  {

		if (u.elementExists(btnNoDeseoAcumularPuntos, 30)) {
			driver.findElement(btnNoDeseoAcumularPuntos).click();
			return true;
		}else {
			return false;
	}}
	
	public void FormaPagoVales() throws InterruptedException {
		
		if (u.elementExists(btnVales, 5)) {
			driver.findElement(btnVales).click();
		}else {
			Assert.fail("No se detectó el botón para pago con Vales");
		}
	}
	
	public void pressEnterVales() throws AWTException {
		
		if (u.elementExists(txtAmountVales, 10)) {
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_ENTER);
		    robot.keyRelease(KeyEvent.VK_ENTER);
		}else {
			Assert.fail("No apareció la ventana de Vales");
		}
	}
    
public void TypeSkuToJournal(String Sku) throws InterruptedException, AWTException {
		
		if (u.elementExists(txtJournal, 3)) {
			
			WebElement ele = driver.findElement(txtJournal);
			u.highlight(ele);
			driver.findElement(txtJournal).sendKeys(Sku);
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
