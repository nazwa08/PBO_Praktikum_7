// Custom Exception untuk validasi nama
public class InvalidNameException extends Exception {
    public InvalidNameException(String message) {
        super(message);
    }
}