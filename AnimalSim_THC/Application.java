import java.util.ArrayList;

public class Application {

	public static void main(String[] args) {
		System.out.println("********************************************* \n"
				+ "              Location Tests  \n"
				+ "*********************************************");
		Location area = new Location();
		int[] settings = area.getCoordinates();
		System.out.println("Empty Constructor: " + settings[0] + ", " + settings[1]);
		Location area2 = new Location(0, 1);
		int[] settings2 = area2.getCoordinates();
		System.out.println("Preferred Constructor: " + settings2[0] + ", " + settings2[1]);
		area.update(2, 3);
		settings = area.getCoordinates();
		System.out.println("Empty Constructor after update: " + 
		settings[0] + ", " + settings[1]);
		System.out.println();
		
		try {
			area2.update(-2, 3);
		}
			catch (InvalidCoordinateException x) {
				System.out.println("Invalid X handled");
			}
		
		try {
			area2.update(2, -3);
		}
		
		catch (InvalidCoordinateException y) {
			System.out.println("Invalid Y handled");
		}
		
		try {
			Location badArea2 = new Location(-5, 8);
		}
		catch (InvalidCoordinateException x2) {
			System.out.println("Preferred Constructor Invalid X handled");
		}
		System.out.println();
		
		System.out.println("********************************************* \n"
				+ "              Animal Tests  \n"
				+ "*********************************************");
		
		//Animal bear = new Animal(); 
		//Animal is an abstract class. Error stated Cannot instantiate the type of animal. 
		Location area3 = new Location(1, 2);
		Animal finch = new Goldfinch(1, area3, 6.0);
		System.out.println("It is " + finch.eat() + " that finches eat berries.");
		System.out.println("It is " + finch.sleep() + " that finches sleep "
				+ "in tree cavities.");
		System.out.println("SimID: " + finch.getSimID());
		System.out.println("Is the finch full: " + finch.getFull());
		System.out.println("Is the finch rested: " + finch.getRested());
		System.out.println();
		
		try {
			Animal badFinch1 = new Goldfinch(-1, area3, 8.0);
		}
		catch (InvalidSimIDException expt1) {
			System.out.println(expt1);
		}
		
		try {
			Animal badFinch2 = new Goldfinch(0, area3, 9.0);
		}
		catch (InvalidSimIDException expt2) {
			System.out.println("Zero SimID test " + expt2);
		}
		finch.setSimID(4);
		System.out.println("New finch SimID: " + finch.getSimID());
		
		try {
			finch.setSimID(0);
		}
		catch (InvalidSimIDException expt3) {
			System.out.println("Setter zero SimID test on finch " + expt3);
		}
		System.out.println("Getter zero SimID test on finch: " + finch.getSimID());
		System.out.println();
		
		System.out.println("********************************************* \n"
				+ "              Goldfinch Tests  \n"
				+ "*********************************************");
		Goldfinch goldfinch = new Goldfinch();
		System.out.println("Goldfinch empty constructor: " + goldfinch);
		Location area4 = new Location(3, 5);
		Goldfinch pcGoldfinch1 = new Goldfinch(1, area4, 7.5);
		System.out.println("Goldfinch preferred constructor: " + pcGoldfinch1);
		try {
			Goldfinch badGoldfinch1 = new Goldfinch(2, area4, 4.9);
		}
		catch (InvalidWingspanException expt4) {
			System.out.println("Preferred constructor wingspan"
					+ " low end bad test: " + expt4);
		}
		try {
			Goldfinch badGoldfinch2 = new Goldfinch(3, area4, 11.1);
		}
		catch (InvalidWingspanException expt5) {
			System.out.println("Preferred constructor wingspan"
					+ " high end bad test: " + expt5);
		}
		System.out.println();
		
		area4 = new Location(7, 9);
		Goldfinch pcGoldfinch2 = new Goldfinch(4, area4, 5.0);
		System.out.println("Preferred constructor wingspan low end "
				+ "good test: " + pcGoldfinch2 );
		area4 = new Location(4, 2);
		Goldfinch pcGoldfinch3 = new Goldfinch(5, area4, 11.0);
		System.out.println("Preferred constructor wingspan high end"
				+ " good test: " + pcGoldfinch3);
		Location area5 = new Location(8,9);
		pcGoldfinch1.fly(area5);
		System.out.println("Updated location: " + pcGoldfinch1);
		System.out.println("Updated location: " + pcGoldfinch2);
		pcGoldfinch1.walk(1);
		System.out.println("Walk y up update: " + pcGoldfinch1);
		pcGoldfinch1.walk(2);
		System.out.println("Walk y down update: " + pcGoldfinch1);
		pcGoldfinch1.walk(3);
		System.out.println("Walk x left update: " + pcGoldfinch1);
		pcGoldfinch1.walk(4);
		System.out.println("Walk x right update: " + pcGoldfinch1);
		System.out.println();
		
		try {
			goldfinch.walk(3);
		}
		catch (InvalidCoordinateException expt6) {
			System.out.println("Bad X catch: " + expt6);
		}
		System.out.println("Failed left walk: " + goldfinch);
		
		try {
			goldfinch.walk(2);
		}
		catch (InvalidCoordinateException expt7) {
			System.out.println("Bad Y catch: " + expt7);
		}
		System.out.println("Failed down walk: " + goldfinch);
		System.out.println();
		
		System.out.println("********************************************* \n"
				+ "              BrownBear Tests  \n"
				+ "*********************************************");
		BrownBear alaskan = new BrownBear();
		System.out.println("BrownBear empty constructor: " + alaskan);
		area4 = new Location(6, 7);
		BrownBear pcGrizzlyBear1 = new BrownBear(1, area4, "Grizzly");
		System.out.println("BrownBear preferred constructor: " + pcGrizzlyBear1);
		
		try {
			BrownBear badPolarBear = new BrownBear(2, area4, "Polar");
		}
		catch (InvalidSubspeciesException expt8) {
			System.out.println("Bad subspecies: " + expt8);
		}
		
		try {
			BrownBear badGrizzlyBear2 = new BrownBear(3, area4, "grizzly");
		}
		catch (InvalidSubspeciesException expt9) {
			System.out.println("Bad spell case: " + expt9);
		}
		
		area4 = new Location(8,6);
		BrownBear alaskanBear2 = new BrownBear(4, area4, "Alaskan");
		System.out.println("Valid subspecies Alaskan: " + alaskanBear2);
		area4 = new Location(7, 10);
		BrownBear siberianBear1 = new BrownBear(5, area4, "Siberian");
		System.out.println("Valid subspecies Siberian: " + siberianBear1);
		System.out.println();
		
		pcGrizzlyBear1.walk(1);
		System.out.println("Grizzly Bear walk y up: " + pcGrizzlyBear1);
		pcGrizzlyBear1.walk(2);
		System.out.println("Grizzly Bear walk y down: " + pcGrizzlyBear1);
		pcGrizzlyBear1.walk(3);
		System.out.println("Grizzly Bear walk x left: " + pcGrizzlyBear1);
		pcGrizzlyBear1.walk(4);
		System.out.println("Grizzly Bear walk x right: " + pcGrizzlyBear1);
		System.out.println("Alaskan Bear stays put: " + alaskanBear2);
		System.out.println();
		
		pcGrizzlyBear1.swim(1);
		System.out.println("Grizzly Bear swim y up: " + pcGrizzlyBear1);
		pcGrizzlyBear1.swim(2);
		System.out.println("Grizzly Bear swim y down: " + pcGrizzlyBear1);
		pcGrizzlyBear1.swim(3);
		System.out.println("Grizzly Bear swim x left: " + pcGrizzlyBear1);
		pcGrizzlyBear1.swim(4);
		System.out.println("Grizzly Bear swim x right: " + pcGrizzlyBear1);
		System.out.println("Alaskan Bear stays put: " + alaskanBear2);
		System.out.println();
		
		try {
			alaskan.walk(3);
		}
		catch (InvalidCoordinateException expt10) {
			System.out.println("Invalid X walk " + expt10);
		}
		System.out.println("After failed left walk test: " + alaskan);
		System.out.println();
		
		try {
			alaskan.swim(2);
		}
		catch (InvalidCoordinateException expt11) {
			System.out.println("Invalid Y swim " + expt11);
		}
		System.out.println("After failed down swim test: " + alaskan);
		System.out.println();
		
		System.out.println("********************************************* \n"
				+ "              Generics Tests  \n"
				+ "*********************************************");
		ArrayList<Animal> animal = new ArrayList<Animal>();
		animal.add(pcGoldfinch1);
		animal.add(pcGoldfinch2);
		animal.add(pcGrizzlyBear1);
		animal.add(siberianBear1);
		
		System.out.println("Animals in the list: ");
		for (int i = 0; i < animal.size(); i++) {
			System.out.println(animal.get(i));
		}

	}

}
