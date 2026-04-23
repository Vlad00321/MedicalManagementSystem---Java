package repository;

public class ExceptionRepository extends Exception{
    private String exceptionMessage;
    public ExceptionRepository(String exceptionMessage) {
        this.exceptionMessage = exceptionMessage;
    }

    public String getExceptionMessage() {
        return exceptionMessage;
    }
}
