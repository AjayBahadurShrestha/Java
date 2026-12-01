//Write a program to calculate area of any four figure: traingle, rectangle, square, circle 
class Overloading{
	public void area(int breadth, int height){
		System.out.println("Area of Triangle: "+(1/(double)2*breadth*height));
	}
	public void area(double length, double breadth){
		System.out.println("Area of Rectangle: "+length*breadth);
	}
	public void area(double radius){
		System.out.println("Area of Circle: "+(22/(double)7*radius*radius));
	}
	public void area(int a){
		System.out.println("Area of Squuare: "+a*a);
	}	
}
class OverloadingArea{
	public static void main(String...args){
		Overloading o1 = new Overloading();
		
		o1.area(5,6);
		o1.area(5.2);
		o1.area(5.0,6.0);
		o1.area(4);
		
		
		
	}
}