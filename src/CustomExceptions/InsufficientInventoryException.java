package CustomExceptions;

public class InsufficientInventoryException extends Exception{

    public InsufficientInventoryException(){
        super("Insufficient Inventory available at the warehouse.");
    }
    public InsufficientInventoryException(String message){
        super(message);
    }



}
