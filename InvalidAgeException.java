// Custom Exception untuk validasi umur
public class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}