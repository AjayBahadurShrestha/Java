class Parent{
	String name;
	int age;
	public void display(){
		System.out.println("Name:" +this.name);
		System.out.println("Name:"+ this.age);
	}
	public Parent(String name , int age){
		System.out.println("Parametrizes constructor of parent....");
		this.name=name;
		this.age=age;
	}
}
class Child extends Parent{
	double fees;
	public void display1(){
		System.out.println("Fees:"+ this.fees);
	}
	public Child(String name, int age, double fees){
		super(name, age);
		System.out.println("Parametrizes Constructor of child...");
		this.fees=fees;
	}
}
class Main1{
	public static void main (String... args){
		Child c1 = new Child("Sanjay",30,500.4);
		c1.display();
		c1.display1();
	}
}