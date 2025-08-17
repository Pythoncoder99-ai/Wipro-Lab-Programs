package DAY9;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class Priority_Queue_inCollections {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Queue<Integer> pq=new PriorityQueue<>();
		
		pq.offer(40);
		pq.offer(30);
		pq.offer(20);
		System.out.println("Queue elements: "+pq);
		
		System.out.println("\n This all elements will display in Ascending order by default\nRemoved elements: "+pq.poll());
		System.out.println("Topmost element: "+pq);
		
		Queue<Integer> pr_q=new PriorityQueue<>(Comparator.reverseOrder()); // now we've assigned our priority in queue to display elements in reverse order by using Comparator.
		System.out.println("Now all elements will display in Reverse order as we've assigned priority to the queue by using Comparator method.");
		pr_q.offer(40);
		pr_q.offer(30);
		pr_q.offer(20);
		System.out.println(pr_q);
		System.out.println("Removed element: "+ pr_q.poll());
		System.out.println("Topmost element: "+pr_q.peek()+"\n"+pr_q);
	}

}
