/*
Palindrome Linked List Check

Problem:
Given a singly linked list, determine whether it is a palindrome (the list reads the same from left to right and right to left).
Example:
Input:  1 → 7 → 5 → 7 → 1
Output: true

Input:  1 → 4 → 7 → 7
Output: false

Approach:
1. Find the middle of the linked list using slow and fast pointers.
2. Reverse the second half of the list.
3. Compare the first half and reversed second half node by node.

Time Complexity: O(n)
Space Complexity: O(1)
*/

package problems;
import core.MySinglyLinkedList;
import nodes.SinglyNode;
public class Palindrome {
    public static SinglyNode findMid(SinglyNode head) {
        SinglyNode fast = head;
        SinglyNode slow = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static boolean isPalindrome(SinglyNode head) {

        if (head == null || head.next == null) {
            return true;
        }

        // Step 1: find middle
        SinglyNode midNode = findMid(head);

        // Step 2: reverse second half
        SinglyNode prev = null;
        SinglyNode curr = midNode;
        SinglyNode next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        // Step 3: compare
        SinglyNode left = head;
        SinglyNode right = prev;

        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }

        return true;
    }

    public static void main(String[] args) {

        MySinglyLinkedList ll = new MySinglyLinkedList();

        ll.addFirst(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(2);
        ll.addLast(1);

        ll.print();

        boolean result = isPalindrome(ll.head);

        System.out.println("Is palindrome: " + result);
    }
}