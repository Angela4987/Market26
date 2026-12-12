package eredua.bean;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import businessLogic.BLFacade;
import domain.Sale;
import domain.Seller;
import exceptions.AdinTxikikoaException;
import exceptions.MustBeLaterThanTodayException;
import exceptions.ParamNullException;
import exceptions.PasahitzDesberdinakException;
import exceptions.PasahitzOkerraException;
import exceptions.SaleAlreadyExistException;
import exceptions.SellerNotExistException;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("UserSession")
@SessionScoped
//Sesioari dagozkion ekintza guztiak kudeatzeko klasea, 
//hemendik ateratzen dira sesioaren buruzko datuak beharrezkoak direnean
public class UserSessionBean implements Serializable{
	/**
	 * 
	 */
	
	private String izena;
	private String abizena;
	private String emaila;
	private String pasahitza1;
	private String pasahitza2;
	private Date jaiotzeData;
	private Seller seller;
	private BLFacade db = FacadeBean.getBusinessLogic();
	
	private static final long serialVersionUID = 1L;
	public String getIzena() {
		if (seller==null) {
			return izena;
		}
		return seller.getName();
	}


	public void setIzena(String izena) {
		this.izena = izena;
	}


	public String getAbizena() {
		return abizena;
	}


	public void setAbizena(String abizena) {
		this.abizena = abizena;
	}


	public String getEmaila() {
		return emaila;
	}


	public void setEmaila(String emaila) {
		this.emaila = emaila;
	}


	public String getPasahitza1() {
		return pasahitza1;
	}


	public void setPasahitza1(String pasahitza1) {
		this.pasahitza1 = pasahitza1;
	}


	public String getPasahitza2() {
		return pasahitza2;
	}


	public void setPasahitza2(String pasahitza2) {
		this.pasahitza2 = pasahitza2;
	}


	public Date getJaiotzeData() {
		return jaiotzeData;
	}


	public void setJaiotzeData(Date jaiotzeData) {
		this.jaiotzeData = jaiotzeData;
	}


	public BLFacade getDb() {
		return db;
	}


	public void setDb(BLFacade db) {
		this.db = db;
	}


	
	
	public String erregistratu(){
		try{
			seller =db.createSeller(izena, abizena, emaila, jaiotzeData, pasahitza1, pasahitza2);
		return "SalerGUI?faces-redirect=true&emaila=";
		
	}catch (MustBeLaterThanTodayException e1) {
		FacesContext.getCurrentInstance().addMessage(null,  
		new FacesMessage("Jaiotze data okerra da")); 
	}catch (ParamNullException e2) {
		FacesContext.getCurrentInstance().addMessage(null,  
		new FacesMessage("Datuak falta dira"));
	}catch (SaleAlreadyExistException e3) {
		FacesContext.getCurrentInstance().addMessage(null,  
		new FacesMessage("Erabiltzaile hori jada sortua dago"));
	}catch (PasahitzDesberdinakException e3) {
		FacesContext.getCurrentInstance().addMessage(null,  
		new FacesMessage("Pasahitzak desberdinak dira"));
	}catch (AdinTxikikoaException e4) {
		FacesContext.getCurrentInstance().addMessage(null,  
		new FacesMessage("Adin txikikoak ezin dira erregistratu"));
	}catch (Exception e) {
		FacesContext.getCurrentInstance().addMessage(null,  
		new FacesMessage("Erabiltzailea ezin da sortu"));
		e.printStackTrace();;
	}
		return null;
	}
	
	public String saioaHasi() {
		try{seller = db.saioaHasi(emaila, pasahitza1);
		new FacesMessage("Erregistratua");
		return "SalerGUI?faces-redirect=true&emaila=";
		
		
				}catch (ParamNullException e2) {
					FacesContext.getCurrentInstance().addMessage(null,  
					new FacesMessage("Datuak falta dira"));
				}catch (SellerNotExistException e3) {
					FacesContext.getCurrentInstance().addMessage(null,  
					new FacesMessage("Erabiltzaile hori ez da existitzen"));
				}catch (PasahitzOkerraException e3) {
					FacesContext.getCurrentInstance().addMessage(null,  
					new FacesMessage("Pasahitza okerra da"));
				}catch (Exception e) {
					FacesContext.getCurrentInstance().addMessage(null,  
					new FacesMessage("Ezin da saioa hasi"));
					e.printStackTrace();;
				}
			return null;
			
	}
	
	public List<Sale> getSales(){
		return seller.getSales();
	}


	public Seller getSeller() {
		return seller;
	}


	public void setSeller(Seller seller) {
		this.seller = seller;
	}
	
	public Seller removeSellerSale(String title, String desc) {
		return db.removeSellerSale(seller.getEmail(), title, desc);
	}
	
	public String removeSeller() {
		 db.removeSeller(seller.getEmail());
		 return "ApplicationLauncher?faces-redirect=true";
	}
	
	public String saioaItxi() {
		    FacesContext.getCurrentInstance()
		                .getExternalContext()
		                .invalidateSession();

		    return "ApplicationLauncher?faces-redirect=true";
		}
	

	

}
