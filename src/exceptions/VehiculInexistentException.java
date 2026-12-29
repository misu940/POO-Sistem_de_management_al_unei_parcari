package exceptions;

public class VehiculInexistentException extends Exception {
    public VehiculInexistentException() {
    }
    public VehiculInexistentException(String msg) {
        super(msg);
    }
}
