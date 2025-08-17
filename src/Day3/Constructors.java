//package Day3;
//
//public class Constructors {
//	Constructors(){
//		System.out.println("Welcome to Construcotrs");
//		
//	}
//	Constructors(int a){
//		System.out.println("The value of a is: "+a);
//	}
//	
//	Constructors(int a, int b){
//		System.out.println(a+b); // Constructor Overloading: multiple constructors having the same name with same/different parameters in same class is called Constructor Overloading.
//	}
//	
//	public class t1{
//		private t1() { // Private constructor.
//			int i=3;
//			System.out.println(i);
//		}
//		
//		int a;
//		int b;
//		t1(){ // default constructor.
//			System.out.println();
//		}
//	}
//	
//	
//	public static void main(String[] args) {
////		Constructors c=new Constructors();// default constructors
//		Constructors c=new Constructors(10);// parameterized constructor
//		Constructors c2=new Constructors(20,30); // Constructor overloading happening here.
//		t1 a=new t1();
//		System.out.println("Value of a is: "+a.i);// Private constructor cannot be callable in main method, thats y showing error.
//		
//		t1 b=new t1();
//		System.out.println("Default constructor");
//		System.out.println("a"+ a.b);
//		
//		
//	}
//}
