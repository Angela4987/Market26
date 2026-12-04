package exceptions;
public class SellerNotExistException extends Exception {
 private static final long serialVersionUID = 1L;
 
 public SellerNotExistException()
  {
    super();
  }
  /**This exception is triggered if the question already exists 
  *@param s String of the exception
  */
  public SellerNotExistException(String s)
  {
    super(s);
  }
}
