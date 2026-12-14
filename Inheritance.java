package soil;

/* We use inheritance mainly for overriding . To inherit a class we use extend . 
 * There are 5 types of inheritance - single , multilevel , multiple , hybrid and hierarchical*/

public class Inheritance {

	public void brave() {
	System.out.println("Animal is brave");
	}
}
	
class buffalo extends Inheritance{
	public void milk() {
	System.out.println("Milky bufallo");
	}
}
	
class test5{
	public static void main(String[] args) {
		
		buffalo b = new buffalo();
		b.brave();
		b.milk();
	}
}

// MULTILEVEL INHERITANCE

class Car{
	public void speed() {
	System.out.println("Car is speeding");
   }
}

class BMW extends Car{
	public void physics() {
		System.out.println("Car is speeding");
	}
}

class XSeries extends BMW{
	public void classic() {
		System.out.println("The seatbelt is wireless");
	}
}

class test6{
	public static void main(String[]args) {
		XSeries X = new XSeries();
			X.speed();
		    X.physics();
		    X.classic();
	}
}

// HIERARCHICALL INHERITANCE
//All the children are inheriting from one parent

class ERP{
	public void student() {
		System.out.println("Many modules");
	}
}

class HRM extends ERP{
	public void manage() {
		System.out.println("Being managed");	
	}
}

class ICT extends ERP{
	public void provide() {
		System.out.println("ICT infrastructure");	
	}
}

class Test8{
	public static void main(String[]args) {
		HRM R = new HRM();
		R.student();
		R.manage();						
	}
}



