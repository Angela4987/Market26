package eredua.bean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.primefaces.event.SelectEvent;

import businessLogic.BLFacade;
import domain.Sale;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

@Named("DataEskaintzakBilatu")
@SessionScoped
public class DataEskaintzakBilatuBean implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private BLFacade facadeBL=FacadeBean.getBusinessLogic();
	private Date data;
	private List<Sale> eskaintzak;
	private Sale hautatutakoEskaintza;
	
	public BLFacade getFacadeBL() {
		return facadeBL;
	}

	public void setFacadeBL(BLFacade facadeBL) {
		this.facadeBL = facadeBL;
	}

	
	//Data bidezko bilaketa egiteko
	public void  eskaintzakLortu() {
		List<Sale> esk = facadeBL.getSales("");
		eskaintzak = new ArrayList<>();
		for (Sale e: esk) {
			System.out.println(e.getPublicationDate());
			if (e.getPublicationDate().getYear() == data.getYear() && e.getPublicationDate().getMonth() == data.getMonth() && e.getPublicationDate().getDay() == data.getDay()) {
				eskaintzak.add(e);
			}
		}
		
		}
		
	

	public List<Sale> getEskaintzak() {
		return eskaintzak;
	}

	public void setEskaintzak(List<Sale> eskaintzak) {
		this.eskaintzak = eskaintzak;
	}
	
	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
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
