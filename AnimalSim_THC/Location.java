
public class Location {
	
	private int xCoord;
	private int yCoord;
	
	public Location() {
		xCoord = 0;
		yCoord = 0;
	}
	
	public Location(int x, int y) {
		update(x, y);
	}
	
	public void update(int x, int y) {
		if (x < 0) {
			throw new InvalidCoordinateException("X", x);
		}
		if (y < 0) {
			throw new InvalidCoordinateException("Y", y);
		}
		xCoord = x;
		yCoord = y;
	}
	
	public int[] getCoordinates() {
		int[] coordinates = {xCoord, yCoord};
		return coordinates;
	}
}
