package exceptions;

public class AdinTxikikoaException extends Exception {
	 private static final long serialVersionUID = 1L;
	 
	 public AdinTxikikoaException()
	  {
	    super();
	  }
	  /**This exception is triggered if the question already exists 
	  *@param s String of the exception
	  */
	  public AdinTxikikoaException(String s)
	  {
	    super(s);
	  }
	}
