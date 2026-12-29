package exceptions;

public class DateInvalideException extends Exception
{
    public DateInvalideException() {}
    public DateInvalideException(String msg)
    {
        super(msg);
    }
}
