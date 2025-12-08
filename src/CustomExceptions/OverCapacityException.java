package CustomExceptions;

public class OverCapacityException extends Exception{

    public OverCapacityException(){
        super("Vehicle capacity exceeded.");
    }
    public OverCapacityException(String message){
        super(message);
    }
}
