package problems;
import core.MySinglyLinkedList;
import nodes.SinglyNode;

public class LinkedListCycle {

 /*
Problem: Detect if a cycle exists in a linked list

Approach:
We use Floyd’s Cycle Detection Algorithm (Tortoise and Hare).

It uses two pointers:
- slow pointer moves one step at a time
- fast pointer moves two steps at a time

If there is a cycle, both pointers will meet at some point.
If there is no cycle, fast pointer will reach null.

Time Complexity: O(n)
Space Complexity: O(1)
*/

    public boolean isCycle(SinglyNode head){
        SinglyNode slow=head;
        SinglyNode fast=head;
        while (fast!=null && fast.next!=null ) { 
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true; //cycle exists
            }

        }
        return false; //no cycle
    }

    /*
Approach to remove cycle (Floyd’s Algorithm):

1. First detect cycle using slow and fast pointers.
   If no cycle is found, simply return.
2. If cycle exists, reset slow pointer to head.
3. There are two cases:

   Case 1: Cycle starts from head
   - If slow == fast, move fast until it reaches the last node of cycle
   - Then break the cycle by setting fast.next = null

   Case 2: Cycle starts somewhere in middle
   - Move slow and fast one step at a time
   - Keep a pointer (prev) to track node before cycle start
   - When slow == fast, that is cycle start
   - Break cycle using prev.next = null

Time Complexity: O(n)
Space Complexity: O(1)
*/

    public void removeCycle(SinglyNode head){
        //detect cycle
        SinglyNode slow=head;
        SinglyNode fast=head;
        boolean cycle=false;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                cycle=true;
                break;
            }
        }
        if(!cycle) return ;

        // find starting node of cycle
        SinglyNode prev=null; //node before cycle start
        slow=head;

        // special case: cycle starts from head
       if(slow == fast){
        while(fast.next != slow){
            fast = fast.next;
        }
        fast.next = null;
        return;
    }

        while(slow!=fast){
            prev=fast;
            slow=slow.next;
            fast=fast.next;
        }
        //remove cycle --> lastNode.next=null
        prev.next=null;
    }

    public static void main(String args[]){
      MySinglyLinkedList ll = new MySinglyLinkedList();

      SinglyNode n1 = new SinglyNode(1);
      SinglyNode n2 = new SinglyNode(2);
      SinglyNode n3 = new SinglyNode(3);
      SinglyNode n4 = new SinglyNode(4);
     
        ll.head = n1;
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;

        // create cycle
        n4.next = n2;

        LinkedListCycle c = new LinkedListCycle();
        System.out.println("is cycle: " + c.isCycle(ll.head));
        c.removeCycle(ll.head);
        System.out.println("After removing cycle:");
        System.out.println("is cycle: " + c.isCycle(ll.head));
    }  
}

