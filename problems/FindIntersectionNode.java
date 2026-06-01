/*
Problem: Intersection of Two Linked Lists

Description:
Two singly linked lists are given. Due to programming error,
the end part of one linked list is connected to another list,
forming an inverted Y-shaped structure.

We need to find the node where both lists intersect.
If no intersection exists, return null.

Approach:
- Compare each node of first list with second list
- If same node (reference), return it

Time Complexity: O(n * m)
Space Complexity: O(1)

Note:
We check reference equality (==), not value equality.
*/

package problems;
import core.MySinglyLinkedList;
import nodes.SinglyNode;
public class FindIntersectionNode {

    public SinglyNode getIntersectionNode(SinglyNode head1, SinglyNode head2){
        SinglyNode temp1=head1;
        while(temp1!=null){
         SinglyNode temp2=head2;
            while(temp2!=null){
                if(temp1==temp2){
                    return temp1;
                }
                temp2=temp2.next;
            }
            temp1=temp1.next;
        }
        return null;

    }

    public static void main(String args[]){
        MySinglyLinkedList ll1 = new MySinglyLinkedList();
        ll1.addLast(4);
        ll1.addLast(5);

        MySinglyLinkedList ll2 = new MySinglyLinkedList();
        ll2.addLast(1);
        ll2.addLast(2);
        ll2.addLast(3);

        // common nodes
        SinglyNode common1 = new SinglyNode(6);
        SinglyNode common2 = new SinglyNode(7);

        common1.next = common2;

        // attach to list 1
        ll1.tail.next = common1;
        ll1.tail = common2;

        // attach to list 2
        ll2.tail.next = common1;
        ll2.tail = common2;

        FindIntersectionNode obj = new FindIntersectionNode();
        SinglyNode intersection = obj.getIntersectionNode(ll1.head, ll2.head);

       if(intersection != null){
       System.out.println(intersection.data);
   } else {
    System.out.println("No intersection");
}
    }
}