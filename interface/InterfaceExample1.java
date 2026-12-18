interface m1{
	int a=10; // public static final
	void show();//public abstract
}

class A implements m1{
	public void show(){//default
		System.out.println("Show()......");
	}
}
class InterfaceExample1{
	public static void main(String[] args){
		A a1= new A();
		a1.show();
		//a1.a=10;
		System.out.println(a1.a);
	}
};