package soil;

class animals{
	
//private field
	private int age;
	
// getter method
	public int getage() {
	return age;
	}
	
// setter method
public void setAge (int age) {
this. age = age;

  }
}
	
class Encapsulation {
public static void main(String[]args) { 

//create an object of a person
animals a1= new animals();

// change age using setter
a1. setAge(12);

// access age using getter
System.out.println("animal age is" + " " + a1. getage());
	}
}


