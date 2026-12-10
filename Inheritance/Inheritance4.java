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
class Inheritance4{
	public static void main(String[] args){
		B b1 = new A(); //case 4
		b1.eat();
		b1.dance();
		b1.show();
	}
}