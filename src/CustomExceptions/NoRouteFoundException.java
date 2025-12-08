package CustomExceptions;

public class NoRouteFoundException extends Exception{


    public NoRouteFoundException(){
        super("No route found between the specified nodes.");
    }
    public NoRouteFoundException(String message){
        super(message);
    }
}
