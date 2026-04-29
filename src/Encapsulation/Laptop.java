package Encapsulation;

public class Laptop {
	private int brightness;

	public int getBrightness() {
		return brightness;
	}

	public void setBrightness(int brightness) {
		if (brightness>=0 && brightness<=100)
		this.brightness = brightness;
		else
			System.out.println("Invalid brightnes");
	}
	

}
