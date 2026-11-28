
public class InvalidSimIDException extends RuntimeException {
	
	public InvalidSimIDException(int simID) {
		super("Invalid Sim ID " + simID);
		System.out.println(getMessage());
		
	}
}
