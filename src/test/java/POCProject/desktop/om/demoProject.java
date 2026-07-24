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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.winium.WiniumDriver;
import org.sikuli.hotkey.Keys;
import org.testng.Assert;

import driverUtil.winApp.WinAppUtil;
import driverUtil.winium.WiniumUtil;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.windows.WindowsDriver;

public class demoProject {
	
	
	WiniumUtil u;
	WiniumDriver driver;
	
	By printerText = By.id("PrinterOutput");
	
	By txtJournal = By.xpath("//*[@AutomationId='txtCode' and @ClassName='TextBox' and @IsEnabled='True']");
	By btnSubtotalizar = By.id("btnTotalizar");
	By btnTiempoAireNo = By.xpath("//*[@ClassName = 'Button' and @AutomationId = 'Btn2']");
	By btnRedondeoNo = By.xpath("//*[@ClassName = 'Button' and @AutomationId = 'btnNo']");
	By btnNoDeseoAcumularPuntos = By.xpath("//*[@AutomationId='btnExit' and @ClassName='Button' and @Name='NO DESEO ACUMULAR PUNTOS EN ESTA COMPRA']");
	By btnVales = By.name("VALES");
	By txtAmountVales = By.id("TxbAmount");
	By btnRegresarVales = By.id("BtnAceptar");
	
	By btnFinancieros = By.name("Financieros");
	By btnRetiroEfectivo = By.xpath("//*[@ClassName = 'Button' and @AutomationId = 'btnMenu']");
	By btnRetiroEfectivotxt = By.xpath("//*[@ClassName='TextBlock']");
	
	By btnPagoExacto = By.id("btn1"); //esta es la declaracion de la variable
	
	By lblRetiroEfectivoOp = By.name("Retiro de Efectivo");
	By lblAccesoAsesor = By.name("Acceso: asesor");
	By lblComsionXconsulta = By.name("1 x $17.00");
	By lblPrecioSkyCero = By.name("1 x $100.00");
	By txtBoxMontoRetiro = By.id("txtAmount");
	By lblRetiroOp = By.name("Realiza Retiro");
	By lblRetiroAviso = By.name("Favor de realizar el retiro");
	By lblNoAlcohol = By.name("No vendas alcohol a menores de edad. Solicita identificacion oficial");
	By lblPayDolar = By.name("¿Pagar con Dolares?");
	By btnYes = By.id("btnYes");
	By lblEliminarServicio = By.name("¿Desea eliminar un servicio?");
	By btnSiEliminar = By.xpath("//*[@Name = 'Sí' and @AutomationId = 'Btn1']");
	By txtCode = By.xpath("//*[@AutomationId='txtCode' and @IsEnabled='True' and @ClassName='TextBox']");
	
	By btnNoDeseoAcumularPuntosv296 = By.id("btnAbandom");
	
	By lblConfirmarRetiroOperativo = By.name("Confirmar...");
	By txtBuscarServicios = By.xpath("//*[@Name='Buscar' and @ClassName='TextBlock']");
	By txtBuscarServiciosNew = By.id("searchBarFoodDrink");
	By btnMenuSKY = By.id("btnMenu");
	By btnAceptarCajeros = By.name("Aceptar");
	By txtPassCajero = By.id("pwdConfirm");
	By btnDesc = By.xpath("//*[@AutomationId='btnSearchByDescription' and @IsEnabled='True']");

	By btnSiConsultar = By.name("SI");

	By btnOpciones = By.id("btnOptions");
	By btnCerrarSesion =  By.xpath("//*[@ClassName = 'Button' and @AutomationId='btnMenu' and @Text = 'Cerrar Sesión']"); //By.id("btnImage");
	By btnLiderAsesor = By.name("Lider / Asesor");
	By btnDevolucion = By.id("btnDevolucionArticulos");
	By lblAsesor = By.name("Le atiende: Asesor Oxxo");
	By btnAceptar = By.name("Aceptar");
	By lblTerminaDevolucion = By.name("Desea terminar la Devolución?");
	By btnSi = By.id("Btn2");
	By tboxFolio = By.className("TJvEdit");
	By frmLinea = By.name("Pago de Servicios en Línea");
	By listJournal = By.id("lvTransactionJournalPromotionInfoList");
	By Journal = By.className("ListBoxItem");
	By btnServicios = By.id("btnServices");
	By btnSkyLinea = By.id("btnImage");
	By btnProcesar = By.name("Procesar");
	By btnConsulta = By.name("Consulta");
	By tboxMontoSky = By.className("TJvValidateEdit");
	By btnSiRetiroOp = By.id("btnAta");
	By lblPlataformaNoDisponible = By.name("Plataforma no disponible, vuelva a intentarlo.");
	By btnPagoEfectivo = By.xpath("//*[@AutomationId='btn1' and @ClassName='Button' and @IsEnabled='True']");
	By boxRedondeo = By.xpath("//*[@ClassName='TextBlock' and @Name= '¿ Quiere ayudar redondeando ?'and @IsEnabled='True']");
	By btnNoRedondeo = By.xpath("//*[@AutomationId='btnNo' and @ClassName='Button' and @IsEnabled='True']");
	By noAcumularPuntos = By.name("NO DESEO ACUMULAR PUNTOS EN ESTA COMPRA");
	By itemListView = By.id("lvTransactionJournalLine");
	By itemListValue = By.xpath("//*[@Name='Oxxo.Xpos.Modules.Sale.Presentation.Model.TxnJournalLine' and @ClassName='ListBoxItem']");
	By txtItemJournalList = By.className("TextBlock");
	By txtMontos = By.className("TJvValidateEdit");
    By lblError = By.xpath("//*[@AutomationId='ExceptionTitle' and @Name='Error']");
    By btnAceptarError = By.name("Aceptar");
    By txtUserName = By.id("txtUserName");
    By ventaTotalBy = By.id("txtTotal");
    By avisofalla = By.className("PopUpMessageWindow");
    By AceptarUNF = By.name("Aceptar");
    By avisoDelphi = By.className("TFrmAviso");
	By aceptardelphi = By.className("TAdvSmoothButton");
	By msjAvisoBy = By.className("TextBlock");
	By btnAceptarMsg = By.id("acceptButton");
	By aviso = By.className("PopUpMessageWindow");
	By listaCajeros 	= By.name("Oxxo.Xpos.Commons.Security.DTO.Info.OperatorInfo");
	By txtCajerosName 	= By.className("TextBlock");
	By btnAcceptCashier = By.name("Aceptar");
	By confirmpass 		= By.className("ConfirmPasswordView");
	By btnCancelar = By.xpath("//*[@Name='Cancelar' and @IsEnabled='True']");
	By btnAceptarAlertaFinDia = By.xpath("//*[@Name='Aceptar' and @IsEnabled='True']");
	By btnOK = By.xpath("//*[@AutomationId='btnOK' and @Name='OK' and @IsEnabled='True']");
	By ServicioPanel = By.className("TXiPanel");
    By btnAceptarFallaSky = By.className("TAdvSmoothButton");
    By pagomixto_btn = By.id("A01");
    
    
    public demoProject(WiniumUtil u) {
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
	    ResultSet articulos = demoProject.sqlExecute(query,urlPV10_212_XposStore, userDB10_212, passDB10_212);
	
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
			driver.findElement(txtJournal).sendKeys(Sku);
			driver.findElement(txtJournal).submit();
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
