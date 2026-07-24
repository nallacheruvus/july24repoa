package co.sa.cls;

import java.util.Arrays;
import java.util.List;

record Position(int x,int y) {
}


public class MnClsI {

	public static void main(String[] args) {
		var pp=new Position(21, 20);
//		prnPosition(pp);
		prnPositionA(pp);
		Position ppa=null;
		String fin="";
//		StringBuilder sb=new StringBuilder();
		for (int i = 1; i < 10000001; i++) {
			fin+="Log("+i+")="+Math.log(i)+";";
//			sb.append("Log("+i+")="+Math.log(i)+";");
		}
//		System.out.println(sb.toString());
	}

	private static void methAg() {
		String empDetails="""
					Employee details:
					Employee No:%d
					Employee name:%s
					Employee Address:%s
				""";
		System.out.println(empDetails.formatted(1112,"Satish N","West street, Darya Gunj,Delhi"));
		var p=new Person(21, "Gunvanth");
		System.out.println(p);
	}

	private static void prnPosition(Object obj) {
		switch(obj) {
		case Position p->System.out.println("Welcome to values "+p.x()+" "+p.y());
		default -> throw new IllegalArgumentException("Unexpected value: " + obj);
		}
	}
	
	private static void prnPositionA(Object obj) {
		switch(obj) {
		case Position(int x,int y)->System.out.println("Welcome to values "+x+" "+y);
		default -> {}
		}
	}
	
	
	private static void methAf() {
		String address="""
				\t West Mada Street
				\t Tirupathi
				\t Andhra Pradesh
				""";
		System.out.println(address);
		String fin="""
				<html><body>
				<p>Hai</p></body>
				</html>
				""";
		System.out.println(fin);
	}

	private static void methAb() {
		String address = "\t West Mada Street\n" + "\t Tirupathi\n" + "\tAndhra Pradesh";
		System.out.println(address);
	}

	private static void methAa() {
		Object obj = List.of(1, 2, 3, 4, 5);
//		if(obj instanceof List) {
//			for (int i:(List<Integer>)obj) {
//				System.out.println(i);
//			}
//		}

		if (obj instanceof List l) {
			System.out.println(l);
		}
	}

}
