package businessLogic;
import java.io.File;
import java.util.Date;
import java.util.List;



import dataAccess.HibernateDataAccess;
import domain.Sale;
import domain.Seller;
import exceptions.AdinTxikikoaException;
import exceptions.MustBeLaterThanTodayException;
import exceptions.ParamNullException;
import exceptions.PasahitzDesberdinakException;
import exceptions.PasahitzOkerraException;
import exceptions.SaleAlreadyExistException;
import exceptions.SellerNotExistException;

import java.awt.image.BufferedImage;
import java.awt.Image;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.InputStream;


/**
 * It implements the business logic as a web service.
 */
public class BLFacadeImplementation  implements BLFacade {
	 private static final int baseSize = 160;

		private static final String basePath="src/main/resources/images/";
	HibernateDataAccess dbManager;

	public BLFacadeImplementation()  {		
		System.out.println("Creating BLFacadeImplementation instance");
		dbManager=new HibernateDataAccess();		
	}
	
    public BLFacadeImplementation(HibernateDataAccess da)  {
		System.out.println("Creating BLFacadeImplementation instance with DataAccess parameter");
		dbManager=da;		
	}
    

	/**
	 * {@inheritDoc}
	 */
 
	public Sale createSale(String title, String description,int status, float price, Date pubDate, String sellerEmail, File file) throws  ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException {
		dbManager.open();
		Sale product=dbManager.createSale(title, description, status, price, pubDate, sellerEmail, file);		
		dbManager.close();
		return product;
   };
	
   /**
    * {@inheritDoc}
    */

	public List<Sale> getSales(String desc){
		dbManager.open();
		List<Sale>  rides=dbManager.getSales(desc);
		dbManager.close();
		return rides;
	}
	
	/**
	    * {@inheritDoc}
	    */

		public List<Sale> getPublishedSales(String desc, Date pubDate) {
			dbManager.open();
			List<Sale>  rides=dbManager.getPublishedSales(desc,pubDate);
			dbManager.close();
			return rides;
		}
	/**
	    * {@inheritDoc}
	    */
	 public BufferedImage getFile(String fileName) {
		return dbManager.getFile(fileName);
	}

    
	public void close() {
		HibernateDataAccess dB4oManager=new HibernateDataAccess();
		dB4oManager.close();

	}

	/**
	 * {@inheritDoc}
	 */
    	
	 public void initializeBD(){
    	dbManager.open();
		dbManager.initializeDB();
		dbManager.close();
	}
    /**
	 * {@inheritDoc}
	 */
     public Image downloadImage(String imageName) {
        File image = new File(basePath+imageName);
        try {
            return ImageIO.read(image);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

	@Override
	public Seller createSeller(String name, String surname, String email, Date birthday, String pas1, String pas2)
			throws ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException, PasahitzDesberdinakException, AdinTxikikoaException {
		dbManager.open();
			 Seller s =dbManager.createSeller(name, surname, email, birthday, pas1, pas2);
		dbManager.close();
		return s;
	}

	@Override
	public Seller saioaHasi(String emaila, String pasahitza1) throws ParamNullException, SellerNotExistException, PasahitzOkerraException {
		dbManager.open();
		Seller s = dbManager.findSeller(emaila, pasahitza1);
		dbManager.close();
		return s;
	}

	@Override
	public List<Sale> getSellerSales(String emaila) {
		dbManager.open();
		List<Sale> s = dbManager.getSellerSales(emaila);
		dbManager.close();
		return s;
	}

	@Override
	public Seller removeSellerSale(String email, String title, String desc) {
		dbManager.open();
		System.out.println("facadera iritsi");
		Seller s= dbManager.removeSellerSale(email,title,desc);
		dbManager.close();
		return s;
	}

	@Override
	public String saveImage(InputStream inputStream, String submittedFileName) throws IOException {
		dbManager.open();
		String s= dbManager.saveImage(inputStream,submittedFileName);
		dbManager.close();
		return s;
	}
	
	@Override
	public Seller removeSeller(String email) {
		dbManager.open();
		Seller s = dbManager.removeSeller(email);
		dbManager.close();
		return s;
	}

    
}

