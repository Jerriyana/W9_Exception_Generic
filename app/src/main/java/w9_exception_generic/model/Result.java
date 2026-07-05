package w9_exception_generic.model;

public class Result<T> {
    private boolean status;
    private String errorMessage;
    private T data;

    private Result(boolean status, String errorMessage, T data) {
        this.status = status; this.errorMessage = errorMessage; this.data = data;
    }

    public static <T> Result<T> success(T data) { return new Result<>(true, null, data); }
    public static <T> Result<T> error(String msg) { return new Result<>(false, msg, null); }

    public boolean isStatus() { return status; }
    public String getErrorMessage() { return errorMessage; }
    public T getData() { return data; }
}
