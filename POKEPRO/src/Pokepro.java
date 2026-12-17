
public class Pokepro {

	String name;
	String emoji;
	String type;
	int	   number;
	
	public Pokepro (String name, String emoji, String type, int number) {
		this.name = name;
		this.emoji = emoji;
		this.type = type;
		this.number = number;
	}
	
	public Pokepro () {
		this.name = "Unknown";
		this.emoji = "Unknown";
		this.type = "Unknown";
		this.number = -1;
	}
}
