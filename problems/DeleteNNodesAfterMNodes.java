/*
Problem: Delete N Nodes After M Nodes in a Linked List

Keep M nodes, then delete next N nodes.
Repeat this process until the end of the list.

Approach:
- Traverse the list using a pointer.
- Keep M nodes by moving a prev pointer forward.
- Skip next N nodes by moving a temp pointer forward.
- Connect the last kept node (prev) to the next valid node (temp).
- Continue until the end of the list.

Time Complexity: O(n)
Space Complexity: O(1)

Example:
Input:  1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8, M = 3, N = 2
Output: 1 -> 2 -> 3 -> 6 -> 7 -> 8
*/

package problems;
import core.MySinglyLinkedList;
import nodes.SinglyNode;

public class DeleteNNodesAfterMNodes {
    public SinglyNode deleteNNodesAfterMNodes(SinglyNode head, int m, int n) {

        SinglyNode temp = head;
        SinglyNode prev = null;

        while (temp != null) {
            for (int i = 0; i < m && temp != null; i++) {
                prev = temp;
                temp = temp.next;
            }

            if (temp == null) break;

            for (int i = 0; i < n && temp != null; i++) {
                temp = temp.next;
            }

         if (prev != null) {
            prev.next = temp;
         }
        }

        return head;
    }

    public static void main(String args[]){
        MySinglyLinkedList ll=new MySinglyLinkedList();
        for(int i=1; i<=10;i++){
            ll.addLast(i);
        }
        ll.print();
        DeleteNNodesAfterMNodes obj=new DeleteNNodesAfterMNodes();
        ll.head=obj.deleteNNodesAfterMNodes(ll.head, 3, 2);
        ll.print();

    }
}