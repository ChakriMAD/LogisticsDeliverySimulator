package CustomExceptions;

public class VehicleNotAvailableException extends Exception{


    public VehicleNotAvailableException(){
        super("No available vehicle found to assign the request.");
    }
    public VehicleNotAvailableException(String message){
        super(message);
    }
}
