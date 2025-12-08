package CustomExceptions;

public class InvalidRequestException extends Exception {
    public InvalidRequestException() {
        super("The delivery request is invalid.");
    }

    public InvalidRequestException(String message) {
        super(message);
    }
}

