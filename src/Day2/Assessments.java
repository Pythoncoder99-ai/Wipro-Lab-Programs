package Day2;
import java.util.Arrays;
import java.util.Scanner;
public class Assessments {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 1.Swappping numbers.
		
//		Scanner sc =new Scanner(System.in);
//		System.out.println("Enter the First number: ");
//		int a=sc.nextInt();
//		System.out.println("Enter second number: ");
//		int b=sc.nextInt();
//		
//		System.out.println("Before Swapping: a= " + a + ", b = "+ b);
//		int temp=a;
//		a=b;
//		b=temp;
//		
//		System.out.println("After Swapping number a = "+ a + ", b = "+ b);
//		
		
		
		// 2. MaxofThree: 
		
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter three numbers: ");
//		int a= sc.nextInt(), b= sc.nextInt(),c=sc.nextInt();
//		int max;
//		if(a>=b && a>=c) max=a;
//		else if(b>=a && b>=c) max=b;
//		else max=c;
//		
//		System.out.println("Maximum of Three Numbers is: "+max);
		
		
		// 3. Leap Year;
		
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter a year: ");
//		int year= sc.nextInt();
//		if((year%4==0 && year %100!=0)|| (year%400==0)) {
//			System.out.println(year + " is a leap year. ");
//		}
//		else {
//			System.out.println(year + "is not a leap year.");
//		
//		}
		
		// Power of number:
		
//		Scanner sc= new Scanner(System.in);
//		System.out.println("Enter a base: ");
//		int base=sc.nextInt();
//		System.out.println("Enter exponent: ");
//		int exp=sc.nextInt();
//		
//		double result=Math.pow(base, exp);
//		
//		System.out.println(base + "^" + exp + " = " + result);
		
		// Factorial Number:

//				Scanner sc=new Scanner(System.in);
//				System.out.println("Enter a number: ");
//				int n= sc.nextInt();
//				int fact=1;
//				for(int i=2;i<=n;i++){
//					fact*=i;
//
//				}
//				System.out.println("Factorial of "+ n + "is : " + fact);
//		
		// Largest Element in Array:
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter size of array: ");
//		int n=sc.nextInt();
//		int[] arr= new int[n];
//		System.out.println("Enter array elements: ");
//		
//		for(int i=0;i<n;i++) {
//			arr[i]=sc.nextInt();
//			
//		}
//		
//		int max=arr[0];
//		for(int i=1; i<n;i++) {
//			if (arr[i]>max) {
//				max =arr[i];
//			}
//		}
//		
//		System.out.println("Largest element is: "+ max);
		
		
		//Concatenation of Two Arrays:
		
//		Scanner sc=new Scanner(System.in);
//		int[] arr1= {1,2,3};
//		int[] arr2= {4,5,6};
//		
//		int[] result=new int[arr1.length+arr2.length];
//		for(int i=0;i<arr1.length;i++) {
//			result[i]=arr1[i];
//			
//		}
//		
//		for(int i=0;i<arr2.length;i++) {
//			result[arr1.length+i]=arr2[i];
//		}
//		
//		System.out.println("Concatenated Array: " + Arrays.toString(result));
//	
		
		// Prime Number:
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter  a number: ");
		int num=sc.nextInt();
		
		boolean isPrime=true;
		
		if(num<=1) {
			isPrime=false;
			
		}else {
			for(int i=2;i<=Math.sqrt(num);i++) {
				if(num%i==0) {
					isPrime=false;
					break;
				}
			}
		}
		
		if(isPrime) {
			System.out.println(num + " is a Prime Number.");
		}
		else {
			System.out.println(num+ " is not a Prime Number! ");
		}
		
		// Convert String to Double:
		
////		Scanner sc=new Scanner(System.in);
////		System.out.println("Enter a decimal number as a string: ");
////		String input=sc.next();
////		
////		try {
////			double value=Double.parseDouble(input);
//			System.out.println("Converted double: "+ value);
//		}
//		catch(NumberFormatException e) {
//			System.out.println("Invalid input: Not a Valid decimal number.");
//		}
//		
		// Vowel and Consonant
				
		
//		        Scanner sc = new Scanner(System.in);
//		        System.out.print("Enter a word or sentence: ");
//		        String input = sc.next().toLowerCase();
//
//		        for (int i = 0; i < input.length(); i++) {
//		            char ch = input.charAt(i);
//		            if (Character.isLetter(ch)) {
//		                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
//		                    System.out.println(ch + " is a Vowel.");
//		                } else {
//		                    System.out.println(ch + " is a Consonant.");
//		                }
//		            } else {
//		                System.out.println(ch + " is not a letter.");
//		            }
//		        }
		   
	}

}
