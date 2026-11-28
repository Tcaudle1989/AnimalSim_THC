
public class InvalidSubspeciesException extends RuntimeException {
	
	public InvalidSubspeciesException(String subspecies) {
		super("Invalid Subspecies " + subspecies);
		System.out.println(getMessage());
	}
}
