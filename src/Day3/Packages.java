package Day3;

public class Packages {
	int id;
	String name;
	String addresss;
	String contact;
	
	public void student_display() {
		System.out.println("Student id is "+ id +
				 "\n Student name is "+ name +"\n Student address is"
				 		+ addresss +"\n Student contact is: "
				 		+contact);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Packages v1=new Packages();
		v1.id=3;// Runtime variables
		v1.name="Shadab"; // Runtime variables
		v1.addresss="Hyd"; // Runtime variables
		v1.contact="99020"; // Runtime variables
		v1.student_display(); 

	}

}
