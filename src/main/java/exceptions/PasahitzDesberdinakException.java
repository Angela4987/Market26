package exceptions;

public class PasahitzDesberdinakException extends Exception {
	 private static final long serialVersionUID = 1L;
	 
	 public PasahitzDesberdinakException()
	  {
	    super();
	  }
	  /**This exception is triggered if the date of the product to sell is previous than today
	  *@param s String of the exception
	  */
	  public PasahitzDesberdinakException(String s)
	  {
	    super(s);
	  }
	}

