class Human{
	String name;
	int age;
	Human(){
		System.out.println("Default constructor");
	}
	Human(String name, int age){
		this();
		System.out.println("Parametrized constructor..");
		this.name=name;
		this.age=age;
		
	}
	public void display(){//instance
	this.greet();
	System.out.println("Name: "+this.name);
	System.out.println("Age: "+this.age);
	

	}
	public void greet(){
		System.out.println("Hello I am Human class I have two member name and age");
	}
}

class HumanMain1{
	public static void main(String... args){
		Human h1 = new Human("PCPS", 20);
		h1.display();
		Human h2 = new Human();
		
	}
}
