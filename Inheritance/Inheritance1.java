//Inheritance
class A{
	public void show(){
		System.out.println("Show() of class A");
	}
	
	public void dance(){
		System.out.println("dance() of class A");
	}
}
class B extends A{
	
	public void eat(){
		System.out.println("eat() of class B");
	}
}
class Inheritance1{
	public static void main(String[] args){
		B b1 = new B();
		b1.eat();
		b1.dance();
		b1.show();
	}
}