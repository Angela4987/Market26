package dataAccess;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

import javax.imageio.ImageIO;

import configuration.UtilDate;
import domain.Sale;
import domain.Seller;
import exceptions.AdinTxikikoaException;
import exceptions.MustBeLaterThanTodayException;
import exceptions.ParamNullException;
import exceptions.PasahitzDesberdinakException;
import exceptions.PasahitzOkerraException;
import exceptions.SaleAlreadyExistException;
import exceptions.SellerNotExistException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class HibernateDataAccess {
	private  EntityManager  db;
	private  EntityManagerFactory emf;
    private static final int baseSize = 160;

    public static final String basePath =
            System.getProperty("user.home") + "/market-images/";

    public String saveImage(java.io.InputStream in, String originalName) throws IOException {
        java.nio.file.Path dir = java.nio.file.Paths.get(basePath);
        java.nio.file.Files.createDirectories(dir);

        String ext = "";
        int i = originalName.lastIndexOf('.');
        if (i >= 0) ext = originalName.substring(i).toLowerCase();
        if (!ext.matches("\\.(jpg|jpeg|png|gif|webp)")) {
            throw new IOException("Formatu baliogabea");
        }

        String name = java.util.UUID.randomUUID() + ext;   //  izen errepikatuak ekidin
        java.nio.file.Files.copy(in, dir.resolve(name));
        return name;                                       // Sale.filen gordetzen dena
    }


     public HibernateDataAccess()  {
		open();

	}
     
    public HibernateDataAccess(EntityManager db) {
    	this.db=db;
    }

	
	
	/**
	 * This method  initializes the database with some products and sellers.
	 * This method is invoked by the business logic (constructor of BLFacadeImplementation) when the option "initialize" is declared in the tag dataBaseOpenMode of resources/config.xml file
	 */	
	public void initializeDB(){
		
		db.getTransaction().begin();

		try { 
			
			Date today = UtilDate.trim(new Date());
			Seller s = db.find(Seller.class, "seller1@gmail.com");
			if (s == null) {
				Seller seller1=new Seller("seller1@gmail.com","Aitor Fernandez","sel1");
				seller1.addSale("futbol baloia", "oso polita, gutxi erabilita", 10, 2,  today, null);
				seller1.addSale("salomon mendiko botak", "44 zenbakia, 3 ateraldi",20,  2,  today, null);
				seller1.addSale("samsung 42\" telebista", "berria, erabili gabe", 175, 1,  today, null);
				db.persist(seller1);
	
			}
			Seller s2 = db.find(Seller.class, "seller2@gmail.com");
			if (s2 == null) {
				Seller seller2=new Seller("seller2@gmail.com","Ane Gaztañaga","sel2");
				seller2.addSale("imac 27", "7 urte, dena ondo dabil", 1, 200,today, null);
				seller2.addSale("iphone 17", "oso gutxi erabilita", 2, 400, today, null);
				seller2.addSale("orbea mendiko bizikleta", "29\" 10 urte, mantenua behar du", 3,225, today, null);
				seller2.addSale("polar kilor erlojua", "Vantage M, ondo dago", 3, 30, today, null);
				db.persist(seller2);
			}
			Seller s3 = db.find(Seller.class, "seller3@gmail.com");
			if (s3 == null) {
				Seller seller3=new Seller("seller3@gmail.com","Test Seller","sel3");
				seller3.addSale("sukaldeko mahaia", "1.8*0.8, 4 aulkiekin. Prezio finkoa", 3,45, today, null);
				db.persist(seller3);

			}
	
			db.getTransaction().commit();
			System.out.println("Db initialized");
		}
		catch (Exception e){
			e.printStackTrace();
		}
	}
	
	
	/**
	 * This method creates/adds a product to a seller
	 * 
	 * @param title of the product
	 * @param description of the product
	 * @param status 
	 * @param selling price
	 * @param category of a product
	 * @param publicationDate
	 * @return Product
 	 * @throws SaleAlreadyExistException if the same product already exists for the seller
	 * @throws ParamNullException 
	 */
	public Sale createSale(String title, String description, int status, float price,  Date pubDate, String sellerEmail, File file) throws  ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException, ParamNullException {
		
		System.out.println(">> DataAccess: createSale=> title= "+title+" seller="+sellerEmail);
		if (title==null || description==null || pubDate==null || sellerEmail==null)
			throw new ParamNullException(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.ParamNullException"));
		try {
			if(pubDate.before(UtilDate.trim(new Date()))) {
				throw new MustBeLaterThanTodayException(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.ErrorSaleMustBeLaterThanToday"));
			}
			//if (file==null)
			//	throw new FileNotUploadedException(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.ErrorFileNotUploadedException"));

			db.getTransaction().begin();
			
			Seller seller = db.find(Seller.class, sellerEmail);
			if (seller.doesSaleExists( title)) {
				db.getTransaction().commit();
				throw new SaleAlreadyExistException(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.SaleAlreadyExist"));
			}

			Sale sale = seller.addSale(title, description, status, price, pubDate, file);

			db.getTransaction().commit();
			System.out.println("sale stored "+sale+ " "+seller);

			return sale;
		} catch (NullPointerException e) {
			db.getTransaction().commit();
			return null;
		}	
	}
	
	/**
	 * This method retrieves all the products that contain a desc text in a title
	 * 
	 * @param desc the text to search
	 * @return collection of products that contain desc in a title
	 */
	public List<Sale> getSales(String desc) {
		System.out.println(">> DataAccess: getProducts=> from= "+desc);

		List<Sale> res = new ArrayList<Sale>();	
		TypedQuery<Sale> query = db.createQuery("SELECT s FROM Sale s WHERE s.title LIKE ?1",Sale.class);   
		query.setParameter(1, "%"+desc+"%");
		
		List<Sale> sales = query.getResultList();
	 	 for (Sale sale:sales){
		   res.add(sale);
		  }
	 	return res;
	}
	
	/**
	 * This method retrieves the products that contain a desc text in a title and the publicationDate today or before
	 * 
	 * @param desc the text to search
	 * @return collection of products that contain desc in a title
	 */
	public List<Sale> getPublishedSales(String desc, Date pubDate) {
		System.out.println(">> DataAccess: getProducts=> from= "+desc);

		List<Sale> res = new ArrayList<Sale>();	
		TypedQuery<Sale> query = db.createQuery("SELECT s FROM Sale s WHERE s.title LIKE ?1 AND s.pubDate <=?2",Sale.class);   
		query.setParameter(1, "%"+desc+"%");
		query.setParameter(2,pubDate);
		
		List<Sale> sales = query.getResultList();
	 	 for (Sale sale:sales){
		   res.add(sale);
		  }
	 	return res;
	}

public void open(){
	 emf = Persistence.createEntityManagerFactory("market");
	    db = emf.createEntityManager();

	    System.out.println("HibernateDataAccess opened");	
	}

	public BufferedImage getFile(String fileName) {
		File file=new File(basePath+fileName);
		BufferedImage targetImg=null;
		try {
             targetImg = rescale(ImageIO.read(file));
        } catch (IOException ex) {
            //Logger.getLogger(MainAppFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
		return targetImg;

	}
	
	public BufferedImage rescale(BufferedImage originalImage)
    {
		System.out.println("rescale "+originalImage);
        BufferedImage resizedImage = new BufferedImage(baseSize, baseSize, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = resizedImage.createGraphics();
        g.drawImage(originalImage, 0, 0, baseSize, baseSize, null);
        g.dispose();
        return resizedImage;
    }
	
public Seller createSeller(String name, String surname, String email, Date birthday, String pasw1,  String pasw2) throws  ParamNullException, MustBeLaterThanTodayException, SaleAlreadyExistException, PasahitzDesberdinakException, AdinTxikikoaException {
		
		System.out.println(">> DataAccess: createSeller=> name = "+name+" email="+email);
		if (name==null || surname==null || email==null || birthday==null || pasw1==null || pasw2==null)
			throw new ParamNullException(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.ParamNullException"));
		if(!pasw1.equals(pasw2)) {
			throw new PasahitzDesberdinakException();
		}
		try {
			if(birthday.after(UtilDate.trim(new Date()))) {
				throw new MustBeLaterThanTodayException(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.ErrorSaleMustBeLaterThanToday"));
			}
			
			Calendar cal = Calendar.getInstance();
			cal.setTime(new Date());
			cal.add(Calendar.YEAR, -18);

			if (birthday.after(cal.getTime())) {
			    throw new AdinTxikikoaException();
			}
			
			db.getTransaction().begin();
			
			if(db.find(Seller.class, email)!=null) {
				db.getTransaction().commit();
				throw new SaleAlreadyExistException(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.SaleAlreadyExist"));
			}

			Seller seller = new Seller(email, name, surname, birthday, pasw1);
			db.persist(seller);

			db.getTransaction().commit();
			System.out.println("seller stored "+name+ " "+email);
			

			return seller;
		} catch (NullPointerException e) {
			db.getTransaction().commit();
			return null;
		}	
	}
	
	
	
	public void close(){
		  if (db != null)
		        db.close();

		    if (emf != null)
		        emf.close();
	}

	public Seller findSeller(String email, String pasw1) throws ParamNullException, SellerNotExistException, PasahitzOkerraException {
		System.out.println(">> DataAccess: findSeller=> email="+email);
		if (email == null || email.trim().isEmpty() || pasw1 == null || pasw1.trim().isEmpty()) {
			throw new ParamNullException(ResourceBundle.getBundle("Etiquetas").getString("DataAccess.ParamNullException"));
		}
			
		Seller s = db.find(Seller.class, email);
		if(s==null) {
			throw new SellerNotExistException();
		}
			
		if(!s.getPasahitza().equals(pasw1)) {
			throw new PasahitzOkerraException();
			}
			

			return s;

		
		}

	public List<Sale> getSellerSales(String email) {
		Seller s = db.find(Seller.class, email);
		return s.getSales();
	}

	public Seller removeSellerSale(String email, String title, String desc) {
		Seller s = db.find(Seller.class, email);
		db.getTransaction().begin();
		s.removeSale(title, desc);
		System.out.println("ezabatuta");
		db.getTransaction().commit();
		return s;

		
	}


	public Seller removeSeller(String email) {
		System.out.println(">> DataAccess: removeSeller=> email="+email);
		
	
			
			db.getTransaction().begin();
			
			Seller s = db.find(Seller.class, email);
			
			db.remove(s); 
				
			db.getTransaction().commit();
			
			return s;
			
		}
	
	
	}
	

