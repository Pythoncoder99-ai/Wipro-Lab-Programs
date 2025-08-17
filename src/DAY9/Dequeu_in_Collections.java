package DAY9;

import java.util.ArrayDeque;

public class Dequeu_in_Collections {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Dequeu:Double ended queue can be used to insert elements at both the side, front and rear and even can be deleted from both the ends.
		
		ArrayDeque<Integer>dq=new ArrayDeque<>();
		dq.offer(23);
		dq.offerFirst(45);// offerFirst() is used to add the element at first index postion.
		dq.offerLast(60); // offerLast() is used to insert element at last index position.
		dq.offer(48);
		System.out.println("Elements added: "+dq);
		
		System.out.println("Topmost Element: "+dq.peek());
		System.out.println("First head element: "+dq.peekFirst());
		System.out.println("Last tail element: "+dq.peekLast());
		
		System.out.println("Removed last element: "+dq.poll());
		System.out.println("Removed first head element: "+dq.pollFirst());
		System.out.println("Removed last tail element: "+dq.pollLast());
		System.out.println("Dequeue Element: "+dq);
	}

}
