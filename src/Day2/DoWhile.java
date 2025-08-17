package Day2;

public class DoWhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int i=123;
		int sum=0;
		while(i>0) {
			
			int digit=i%10;
			sum+=digit;
			
		}
		
		System.out.println(sum);
	}

}
