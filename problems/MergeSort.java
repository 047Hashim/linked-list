/*
Merge Sort for Singly Linked List

Approach:
- Divide the list using slow/fast pointer
- Recursively sort both halves
- Merge sorted halves

Time Complexity: O(n log n)
Space Complexity: O(log n) recursion stack
*/

package problems;
import core.MySinglyLinkedList;
import nodes.SinglyNode;

public class MergeSort {
    public static SinglyNode mergeSort(SinglyNode head){
        if(head == null || head.next == null){
            return head;
        }

        SinglyNode mid = getMid(head);

        SinglyNode rightHead = mid.next;
        mid.next = null;

        SinglyNode newLeft = mergeSort(head);
        SinglyNode newRight = mergeSort(rightHead);

        return merge(newLeft, newRight);
    }

    private static SinglyNode getMid(SinglyNode head){
        SinglyNode slow = head;
        SinglyNode fast = head.next; // fast starts from head.next so slow ends at last node of left half (for clean split)

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    private static SinglyNode merge(
        SinglyNode lefthead,
        SinglyNode righthead
    ){
        SinglyNode dummy = new SinglyNode(-1);
        SinglyNode temp = dummy;

        while(lefthead != null && righthead != null){
            if(lefthead.data <= righthead.data){
                temp.next = lefthead;
                lefthead = lefthead.next;
            } else {
                temp.next = righthead;
                righthead = righthead.next;
            }
            temp = temp.next;
        }

        while(lefthead != null){
            temp.next = lefthead;
            lefthead = lefthead.next;
            temp = temp.next;
        }

        while(righthead != null){
            temp.next = righthead;
            righthead = righthead.next;
            temp = temp.next;
        }

        return dummy.next;
    }

    public static void main(String args[]){

        MySinglyLinkedList ll = new MySinglyLinkedList();

        ll.addFirst(3);
        ll.addFirst(4);
        ll.addFirst(5);
        ll.addLast(1);
        ll.addLast(2);

        System.out.println("Before sorting :");
        ll.print();

        ll.head = mergeSort(ll.head);

        System.out.println("After sorting :");
        ll.print();
    }
}
