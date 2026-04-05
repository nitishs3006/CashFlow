package in.myapp.cashflow.exception;

public class ApprovalRequiredException extends RuntimeException {
    private static final long serialVersionUID = 1L;

	public ApprovalRequiredException(String message) { super(message); }
}

