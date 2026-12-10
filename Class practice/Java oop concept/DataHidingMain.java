class Human{
	String name;
	int age;

	Human(String name, int age){
		System.out.println("Parametrized constructor..");
		this.name=name;
		this.age=age;
		
	}
	public void display(){//instance
	this.greet();
	System.out.println("Name: "+this.name);
	System.out.println("Age: "+this.age);
	


}

class DataHidingMain{
	public static void main(String... args){
		Human h1 = new Human("PCPS", 20);
		h1.display();
		System.out.println(h1.name);
		
	}
}
