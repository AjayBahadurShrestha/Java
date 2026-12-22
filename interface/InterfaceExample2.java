interface m1{
	void show(); // public abstract
	String lunch();
}
class A implements m1{
	public void show(){ // default
		System.out.println("show()...");
	}
	public String lunch(){ // default
		System.out.println("lunch()...");
		return "lunch";
	}
}
class InterfaceExample2{
	public static void main(String... args){
		A a1 = new A();
		a1.show();
		a1.lunch();
	}
}