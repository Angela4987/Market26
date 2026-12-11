package eredua.bean;
import java.io.Serializable;
import java.util.List;

import org.primefaces.event.SelectEvent;

import businessLogic.BLFacade;
import domain.Sale;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named("EskaintzakKontsultatu")
@SessionScoped
public class EskaintzakKontsultatuBean implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private BLFacade facadeBL=FacadeBean.getBusinessLogic();
	private String desc;
	private List<Sale> eskaintzak;
	private Sale hautatutakoEskaintza;
	
	public BLFacade getFacadeBL() {
		return facadeBL;
	}

	public void setFacadeBL(BLFacade facadeBL) {
		this.facadeBL = facadeBL;
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	//Deskripzioa duten eskaintzak lortu
	public void  eskaintzakLortu() {
		setEskaintzak(facadeBL.getSales(desc));
		}
		
	

	public List<Sale> getEskaintzak() {
		return eskaintzak;
	}

	public void setEskaintzak(List<Sale> eskaintzak) {
		this.eskaintzak = eskaintzak;
	}

	public Sale getHautatutakoEskaintza() {
		return hautatutakoEskaintza;
	}

	public void setHautatutakoEskaintza(Sale hautatutakoEskaintza) {
		this.hautatutakoEskaintza = hautatutakoEskaintza;
	}
	
	//Egoeren itzultzailea
	public String egoeraText(Integer status) {
	    switch (status) {
	        case 0:
	            return "Berria";
	        case 1:
	            return "Oso ona";
	        case 2:
	            return "Egokia";
	        case 3:
	            return "Oso zaharra";
	        default:
	            return "Ezezaguna";
	    }
	}
	public void onEventSelect(SelectEvent event) { 
		this.hautatutakoEskaintza=(Sale)event.getObject();  
		// Egia esan, selection="#{login.mota}" atributuarekin ere lortzen da 
}
	
}
