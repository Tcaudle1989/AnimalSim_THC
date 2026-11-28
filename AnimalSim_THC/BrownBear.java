
public class BrownBear extends Animal implements Walkable, Swimmable{
	
	private String subSpecies;
	
	public BrownBear() {
		super();
		subSpecies = "Alaskan";
	}
	
	public void setSubSpecies(String subSpec) {
		if (!(subSpec.equals("Alaskan") || subSpec.equals("Asiatic") ||
				subSpec.equals("European") || subSpec.equals("Grizzly")
				 || subSpec.equals("Kodiak") || subSpec.equals("Siberian"))) {
			throw new InvalidSubspeciesException(subSpec);
		}
			this.subSpecies = subSpec;
	}
	
	public BrownBear(int simID, Location l, String subSpecies) {
		super(simID, l);
		setSubSpecies(subSpecies);
		}
	public String getSubSpecies() {
		return subSpecies;
	}
	
	@Override
	public String toString() {
		int subSpecLocale[] = location.getCoordinates();
		return "BrownBear " + simID + " is found at location: " + subSpecLocale[0] +
				", " + subSpecLocale[1] + " and is type: " + subSpecies;
	}
	
	//up = 1, down = 2, left = 3, right = 4
	@Override
	public void walk(int direction) {
		int move2[] = location.getCoordinates();
		if (direction == 1) {
			location.update(move2[0], move2[1] + 3);
		}
		else if (direction == 2) {
			location.update(move2[0], move2[1] - 3);
		}
		else if (direction == 3) {
			location.update(move2[0] - 3, move2[1]);
		}
		else if (direction == 4) {
			location.update(move2[0] + 3, move2[1]);
		}
	}
	
	//up = 1, down = 2, left = 3, right = 4
	@Override
	public void swim(int direction) {
		int swimDirect[] = location.getCoordinates();
		if (direction == 1) {
			location.update(swimDirect[0], swimDirect[1] + 2);
		}
		else if (direction == 2) {
			location.update(swimDirect[0], swimDirect[1] - 2);
		}
		else if (direction == 3) {
			location.update(swimDirect[0] - 2, swimDirect[1]);
		}
		else if (direction == 4) {
			location.update(swimDirect[0] + 2, swimDirect[1]);
		}
	}
}
