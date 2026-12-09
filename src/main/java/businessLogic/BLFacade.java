package businessLogic;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.List;

import domain.Sale;
import domain.Seller;
import exceptions.AdinTxikikoaException;
import exceptions.MustBeLaterThanTodayException;
import exceptions.ParamNullException;
import exceptions.PasahitzDesberdinakException;
import exceptions.PasahitzOkerraException;
import exceptions.SaleAlreadyExistException;
import exceptions.SellerNotExistException;
import java.awt.Image;

/**
 * Interface that specifies the business logic.
 */

public interface BLFacade  {
	  

	/**
	 * This method creates/adds a product to a seller
	 * 
	 * @param title of the product
	 * @param description of the product
	 * @param status 
	 * @param selling price
	 * @param category of a product
	 * @param publicationDate
	 * @return Sale
	 */
   
	public Sale createSale(String title, String description, int status, float price, Date pubDate, String sellerEmail, File file) throws  ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException;
	
	
	/**
	 * This method retrieves the products that contain desc
	 * 
	 * @param desc the text to search
	 * @return collection of sales that contain desc 
	 */
	 public List<Sale> getSales(String desc);
	
	/**
	 * 	 * This method retrieves the products that contain a desc text in a title and the publicationDate today or before
	 * 
	 * @param desc the text to search
	 * @param pubDate the date  of the publication date
	 * @return collection of sales that contain desc and published before pubDate
	 */
	 public List<Sale> getPublishedSales(String desc, Date pubDate);

	
	/**
	 * This method calls the data access to initialize the database with some sellers and products.
	 * It is only invoked  when the option "initialize" is declared in the tag dataBaseOpenMode of resources/config.xml file
	 */	
	 public void initializeBD();
	
		
	 public Image downloadImage(String imageName);
	 
	 public Seller createSeller(String name, String surname, String email,Date birthday, String  pas1, String pas2) throws  ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException, PasahitzDesberdinakException, AdinTxikikoaException;


	 public Seller saioaHasi(String emaila, String pasahitza1) throws ParamNullException, SellerNotExistException, PasahitzOkerraException;


	 public List<Sale> getSellerSales(String emaila);


	 public Seller removeSellerSale(String email, String title, String desc);


	 public String saveImage(InputStream inputStream, String submittedFileName) throws IOException;


	 public Seller removeSeller(String email);
	

	
}
