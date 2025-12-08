package CustomExceptions;

public class DuplicateNodeException extends Exception {
    public DuplicateNodeException() {
        super("Duplicate node encountered in the graph.");
    }

    public DuplicateNodeException(String message) {
        super(message);
    }
}
