package co.sa.cls;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

public class MnClsF {

	public static void main(String[] args) throws ParseException {
		NumberFormat shortForm=NumberFormat.getCompactNumberInstance(new Locale("en","US"),NumberFormat.Style.SHORT);
		NumberFormat longForm=NumberFormat.getCompactNumberInstance(new Locale("en","US"),NumberFormat.Style.LONG);
		System.out.println("1000--->"+shortForm.format(1000));
		System.out.println("10000--->"+shortForm.format(10000));
		System.out.println("7000--->"+shortForm.format(7000));
		System.out.println("*********".repeat(3));
		System.out.println("1000--->"+longForm.format(1000));
		System.out.println("10000--->"+longForm.format(10000));
		System.out.println("7000--->"+longForm.format(7000));
		System.out.println("*********".repeat(3));
		NumberFormat numForm=NumberFormat.getCompactNumberInstance(new Locale("en","US"),NumberFormat.Style.SHORT);
		System.out.println("1 thousand..."+numForm.parse("1 thousand"));
		System.out.println("1k..."+shortForm.parse("10k"));
	}

}
