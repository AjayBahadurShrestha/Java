class Overloading{
	public void show(){
		System.out.println("show() with 0 parameter");
	}
	public void show(int a){
		System.out.println("show() with 1 parameter");
	}
	public void show(int a, int b){
		System.out.println("show() with 2 parameter");
	}
	public void show(int a, float b){
		System.out.println("show() with 2 (int, float) parameter");
	}	
}
class OverloadingExample{
	public static void main(String...args){
		Overloading o1 = new Overloading();
		o1.show();
		o1.show(12,12.5f);
	}
}