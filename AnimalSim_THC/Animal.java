
public abstract class Animal {
	
	protected int simID;
	protected Location location;
	protected boolean full;
	protected boolean rested;
	
	public Animal() {
		simID = 0;
		location = new Location(0, 0);
		full = false;
		rested = true;
	}
	
	public Animal(int simID, Location l) {
		setSimID(simID);
		this.location = l;
		full = false;
		rested = true;
	}
	
	public void setSimID(int simID) {
		if (simID <= 0) {
			throw new InvalidSimIDException(simID);
		}
		this.simID = simID;
	}
	
	public int getSimID() {
		return simID;
	}
	
	public boolean eat() {
		double randDouble = Math.random();
		if (randDouble <= .5) {
			full = false;
		}
		else {
			full = true;
		}
		return full;
	}
	
	public boolean sleep() {
		double randSleep = Math.random();
		if (randSleep <= .5) {
			rested = false;
		}
		else {
			rested = true;
		}
		return rested;
	}
	
	public Location getLocation() {
		return location;
	}
	
	public void setLocation(Location location) {
		this.location = location;
	}
	
	public boolean getFull() {
		return full;
	}
	
	public void setFull(boolean full) {
		this.full = full;
	}
	
	public boolean getRested() {
		return rested;
	}
	
	public void setRested(boolean rested) {
		this.rested = rested;
	}
		
}

