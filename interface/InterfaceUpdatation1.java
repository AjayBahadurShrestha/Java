interface m1{
	void show();
	String name();
	private void greet(){
		System.out.println("Hello interface m1");
	}
	default void sleep(){
		greet();
		System.out.println("Updated method sleep()");
	}
	
	
	static void sleep1(){
		System.out.println("Updated method sleep1()");
	}
}
class Lbef implements m1{
	public void show(){
		System.out.println("Show()");
	}
	public String name(){
		System.out.println("name()");
		return "name()";
	}
}


class pcps implements m1{
	public void show(){
		System.out.println("Show()");
	}
	public String name(){
		System.out.println("name()");
		return "name()";
	}
}

class InterfaceUpdatation1{ 
	public static void main(String... args){
		Lbef l1 = new Lbef();
		l1.show();
		l1.name();
		l1.sleep();
		m1.sleep1();
		
		pcps p1 = new pcps();
		p1.show();
		p1.name();
		p1.sleep();
	}
}
