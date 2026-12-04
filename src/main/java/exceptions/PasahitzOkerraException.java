package exceptions;

public class PasahitzOkerraException extends Exception {
	 private static final long serialVersionUID = 1L;
	 
	 public PasahitzOkerraException()
	  {
	    super();
	  }
	  /**This exception is triggered if the date of the product to sell is previous than today
	  *@param s String of the exception
	  */
	  public PasahitzOkerraException(String s)
	  {
	    super(s);
	  }
	}



