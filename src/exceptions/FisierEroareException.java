package exceptions;

public class FisierEroareException extends  Exception{
    public FisierEroareException(String msg) {
        super(msg);
    }
    public FisierEroareException(String msg, Throwable t)
    {
        super(msg, t);
    }
}
