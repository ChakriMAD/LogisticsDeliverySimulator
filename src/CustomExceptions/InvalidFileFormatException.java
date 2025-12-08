package CustomExceptions;

public class InvalidFileFormatException extends Exception{
    public InvalidFileFormatException(){
        super("The input file format  is invalid.");
    }
    public InvalidFileFormatException(String message){
        super(message);
    }
}
