//Write a program to calculate area of any four figure: traingle, rectangle, square, circle 

class OverloadingMain{
	public static void main(){
		System.out.println("Main with 0 parmeter");
	}
	public static void main(String args){
		System.out.println("Main with 1 String parmeter");
	}
	public static void main(int a, String b){
		System.out.println("Main with 2 (int, Sting) parmeter");
	}
	public static void main(int a){
		System.out.println("Main with 1 int parameter");
	}	
	public static void main(String args[]){
		System.out.println("Main with 1 String.. parameter");
		OverloadingMain.main();
		OverloadingMain.main("Ajay");
	}	
}
