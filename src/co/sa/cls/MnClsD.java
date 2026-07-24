package co.sa.cls;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MnClsD {
	public static void main(String[] args) throws IOException {
		var day="";
		var dayType="";
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter the day of the week");
		day=br.readLine().toUpperCase();
		dayType=switch(day) {
		case "MONDAY","TUESDAY","WEDNESDAY","THURSDAY","FRIDAY"->"Working day";
		case "SATURDAY","SUNDAY"->"Weekend";
		default->"Invalid day";
		};
		System.out.println(dayType);
	}

	private static void methA() {
		var i = 10;
		var res = switch (i) {
		case 5, 10 -> "Five or ten";
		case 15, 20 -> "Fifteen or twenty";
		default -> "None";
		};
		System.out.println(res);
	}

	private static void methB() {
		var i = 10;
		var res = switch (i) {
		case 5 -> "Five";
		case 10 -> "Ten";
		default -> "None";
		};

		System.out.println(res);
	}

	private static void methC() {
		var i = 10;
		var pp = switch (i) {
		case 5, 10:
			yield ("The value is either 5 or ten");
		case 15, 20:
			yield ("The value is either 15 or 20");
		default:
			yield ("Doesnt match");
		};

		System.out.println(pp);
	}

}
