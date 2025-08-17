package Day3;

public class Oops_Basic {
//	int a=10;// Global Variable
//	int b=20;// Global Variable
//	int c=30;// Global Variable
//	
//	public void add() {
//		System.out.println(a+b);
//	}
//	
//	public void sub() {
//		System.out.println(a-b);
//	}
//	
//	public void mul() {
//		System.out.println(a*b);
//	}
	
	// Another program:
	
	int studId=1;
	char Grade='A';
	String Address="Hyd";
	
	public void StdDetails() {
		System.out.println(studId + " "+ Grade+ " "+ Address);
	}
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Oops_Basic a=new Oops_Basic();// a is reference 
//		a.add();
//		a.sub();
//		a.mul();
		
		a.StdDetails();

	}

}
