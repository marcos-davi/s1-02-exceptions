package level1.exercise1;

public class EmptySaleException extends  Exception {
    public EmptySaleException(String message) {
        super("No sale found for " + message);
    }
}
