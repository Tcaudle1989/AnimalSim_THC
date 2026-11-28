
public class InvalidWingspanException extends RuntimeException {
	
	public InvalidWingspanException(double wingSpan) {
		super("Invalid Wingspan " + wingSpan);
		System.out.println(getMessage());
	}
}
