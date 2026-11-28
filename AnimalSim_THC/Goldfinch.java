
public class Goldfinch extends Animal implements Flyable, Walkable {
	
	private double wingSpan;
	
	public Goldfinch() {
		super();
		wingSpan = 9.0;
		
	}
	
	public void setWingSpan(double wingSpan) {
		if (wingSpan < 5.0 || wingSpan > 11.0) {
			throw new InvalidWingspanException(wingSpan);
		}
		this.wingSpan = wingSpan;
	}
	
	public Goldfinch(int simID, Location l, double ws) {
		super(simID, l);
		setWingSpan(ws);
	}
	
	public double getWingSpan() {
		return wingSpan;
	}
	
	@Override
	public String toString() {
		int[] locale = location.getCoordinates();
		return "Goldfinch " + simID + " is found at location: " + locale[0] + ", " + locale[1]
				+ ", and has a wingspan of: " + wingSpan;
	}
	
	@Override
	public void fly(Location destination) {
		int[] zone = destination.getCoordinates();
		location.update(zone[0], zone[1]); 	
	}
	
	//up = 1, down = 2, left = 3, right = 4
	@Override
	public void walk(int direction) {
		int[] move = location.getCoordinates();
		if (direction == 1) {
			location.update(move[0], move[1] + 1);
		}
		else if (direction == 2) {
			location.update(move[0], move[1] - 1);
		}
		else if (direction == 3) {
			location.update(move[0] - 1, move[1]);
		}
		else if (direction == 4) {
			location.update(move[0] + 1, move[1]);
		}
	}
}
