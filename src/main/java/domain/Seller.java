package domain;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import jakarta.persistence.*;

@Entity
public class Seller implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;



	@Id 
	private String email;
	private String name; 
	private String surname;
	private String pasahitza;
	private Date birthday;
	@OneToMany(mappedBy = "seller",
	           fetch = FetchType.EAGER,
	           cascade = CascadeType.ALL,
	           orphanRemoval = true)
	private List<Sale> sales=new ArrayList<Sale>();

	public Seller() {
		
	}
	
	public Seller(String email, String name, String surname, Date birthday, String pasw1) {
		this.email = email;
		this.name = name;
		this.surname = surname;
		this.birthday = birthday;
		this.setPasahitza(pasw1);
	}

	public Date getBirthday() {
		return birthday;
	}

	public void setBirthday(Date birthday) {
		this.birthday = birthday;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public Seller(String email, String name, String pasahitza) {
		this.email = email;
		this.name = name;
		this.setPasahitza(pasahitza);
	}
	
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	public List<Sale> getSales() {
		return sales;
	}

	public void setSales(List<Sale> sales) {
		this.sales = sales;
	}
	

	
	
	public String toString(){
		return email+";"+name+sales;
	}
	
	/**
	 * This method creates/adds a sale to a seller
	 * 
	 * @param title of the sale
	 * @param description of the sale
	 * @param status 
	 * @param selling price
	 * @param publicationDate
	 * @return Sale
	 */
	
	


	public Sale addSale(String title, String description, int status, float price,  Date pubDate, File file)  {
		
		Sale sale=new Sale(title, description, status, price,  pubDate, file, this);
        sales.add(sale);
        return sale;
	}
	/**
	 * This method checks if the ride already exists for that driver
	 * 
	 * @param from the origin location 
	 * @param to the destination location 
	 * @param date the date of the ride 
	 * @return true if the ride exists and false in other case
	 */
	
	
	public boolean doesSaleExists(String title) {
		for (Sale s:sales)
			if ( s.getTitle().compareTo(title)==0 )
			 return true;
		return false;
	}
		
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Seller other = (Seller) obj;
		if (email != other.email)
			return false;
		return true;
	}

	/*public boolean doesSaleExist(String title, String description, int status, float price, Date pubDate) {
		// TODO Auto-generated method stub
		return true;
	}*/

	public Sale removeSale (String title, String description)
	{
		Iterator<Sale> it = sales.iterator();

    while (it.hasNext()) {
        Sale s = it.next();

        if (s.getTitle().equals(title)
                && s.getDescription().equals(description)) {

            it.remove();
            return s;
        }
    }

    return null;
}

	public String getPasahitza() {
		return pasahitza;
	}

	public void setPasahitza(String pasahitza) {
		this.pasahitza = pasahitza;
	}

	public String getSurname() {
		return surname;
	}
	
	
}
