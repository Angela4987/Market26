package eredua.bean;

import java.io.Serializable;
import java.util.List;

import org.primefaces.event.SelectEvent;

import businessLogic.BLFacade;
import domain.Sale;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("NireEskaintzak")
@SessionScoped
public class NireEskaintzakBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private BLFacade facadeBL=FacadeBean.getBusinessLogic();
	private String desc;
	private List<Sale> eskaintzak;
	private Sale hautatutakoEskaintza;
	@Inject
	private UserSessionBean us;
	
	public NireEskaintzakBean() {
		
	}
	
	 @PostConstruct
	    public void init() {
	        eskaintzakLortu();
	    }
	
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

	public void  eskaintzakLortu() {
		setEskaintzak(facadeBL.getSellerSales(us.getSeller().getEmail()));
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
	public void onEventSelect(SelectEvent event) { 
		this.hautatutakoEskaintza=(Sale)event.getObject();  
		
	}	
	
	public String xehetasunak() {
		if (hautatutakoEskaintza != null) {
			return "NireXehetasunak?faces-redirect=true";
		}
		return null;
	}
		public void ezabatu() {
		if(hautatutakoEskaintza!=null) {
			us.removeSellerSale(hautatutakoEskaintza.getTitle(), hautatutakoEskaintza.getDescription());
			eskaintzakLortu();
		}
	
	}
}

