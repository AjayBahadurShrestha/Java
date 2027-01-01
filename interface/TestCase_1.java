abstract class A{
	String name;
	int age;
	A(String name, int age){
		System.out.println("Object hashcode: "+ this.hashCode());
		this.name= name;
		this.age=age;
	}
	public void display(){
		System.out.println("Name:"+ this.name);
		System.out.println("Name:"+ this.name);
	}
	public abstract void m1();
}
class B extends A{
	String college;
	double fees;
	B(String name, int age,String college, double fees){
		super(name, age);
		System.out.println("Object hashcode: "+ this.hashCode());
		this.college= college;
		this.fees=fees;
	}
	public void display1(){
		System.out.println("College:"+ this.college);
		System.out.println("fees:"+ this.fees);
	}
	public void m1(){
		System.out.println("m1() of parent class A");
	}
}
class TestCase_1{
	public static void main(String... args){
		B b1 = new B("Sanjay Khan", 67, "Lbef College", 122321);
		b1.display();
		b1.display1();
	}
}