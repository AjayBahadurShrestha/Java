//anonymous class
abstract class A{
	public abstract void show();
	public abstract void sleep();
}

class AbstractionExample2{
	public static void main(String... args){
		A a1 = new A(){
			public void show(){
				System.out.println("show() method of class A");
			}
			public void sleep(){
				System.out.println("sleep() method of class A");
			}
		};
		a1.show();
		a1.sleep();
	}
}