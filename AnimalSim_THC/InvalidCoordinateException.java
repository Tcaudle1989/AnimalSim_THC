
public class InvalidCoordinateException extends RuntimeException {
	
	public InvalidCoordinateException(String label, int z) {
		super("Invalid " + label + " Coordinate: " + z);
		System.out.println(getMessage());
		
	}
}
