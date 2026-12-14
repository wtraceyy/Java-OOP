package soil;


class Student{
	private String name = "James";
	public String getName() {
		return name;
	}
}

public class Encapsulation2{
	public static void main(String[]args) {
		Student S = new Student();
		System.out.println(S.getName());
	}
}


