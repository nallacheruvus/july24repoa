package co.sa.cls;

public record Person(int id,String name) {
	public Person{//Compact Constructor
		System.out.println("Iam Person record");
	}
}
