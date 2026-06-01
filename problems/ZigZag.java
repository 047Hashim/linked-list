/*
Problem:
Given a singly linked list:
L1 → L2 → L3 → ... → Ln

Rearrange the list in zig-zag order:
L1 → Ln → L2 → Ln-1 → L3 → Ln-2 → ...

Approach:
1. Find the middle of the linked list (slow/fast pointer).
2. Split the list into two halves.
3. Reverse the second half.
4. Merge both halves alternately to form zig-zag order.

Time Complexity: O(n)
Space Complexity: O(1)
*/

package problems;
import core.MySinglyLinkedList;
import nodes.SinglyNode;
public class ZigZag {
    public static SinglyNode zigZag(SinglyNode head) {
        if (head == null || head.next == null) return head;

        // Step 1: Find middle
        SinglyNode slow = head;
        SinglyNode fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        SinglyNode mid = slow;

        // Step 2: Reverse second half
        SinglyNode prev = null;
        SinglyNode curr = mid.next;
        mid.next = null;

        while (curr != null) {
            SinglyNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // Step 3: Merge two halves in zig-zag order
        SinglyNode left = head;
        SinglyNode right = prev;

        while (left != null && right != null) {
            SinglyNode nextLeft = left.next;
            SinglyNode nextRight = right.next;

            left.next = right;
            right.next = nextLeft;

            left = nextLeft;
            right = nextRight;
        }
        return head;
    }

    public static void main(String args[]) {

        MySinglyLinkedList ll = new MySinglyLinkedList();

        ll.addFirst(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);

        ll.print();

        ll.head=zigZag(ll.head);

        ll.print();
    }
}