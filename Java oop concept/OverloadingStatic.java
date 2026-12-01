//Write a program to calculate area of any four figure: traingle, rectangle, square, circle 
class Overloading{
	public static void area(int breadth, int height){
		System.out.println("Area of Triangle: "+(1/(double)2*breadth*height));
	}
	public static void area(double length, double breadth){
		System.out.println("Area of Rectangle: "+length*breadth);
	}
	public static void area(double radius){
		System.out.println("Area of Circle: "+(22/(double)7*radius*radius));
	}
	public static void area(int a){
		System.out.println("Area of Squuare: "+a*a);
	}	
}
class OverloadingStatic{
	public static void main(String...args){

		
		Overloading.area(5,6);
		Overloading.area(5.0,6.0);
		Overloading.area(5.2);
		Overloading.area(4);
		
		
		
	}
}