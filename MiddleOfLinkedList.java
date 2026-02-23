// Definition for singly-linked list
class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

public class MiddleOfLinkedList {

    // Method to find the middle node
    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // Move fast 2 steps and slow 1 step at a time
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // slow now points to the middle node
        return slow;
    }

    // Helper method to print a list from a given node
    public void printList(ListNode node) {
        while (node != null) {
            System.out.print(node.val + " ");
            node = node.next;
        }
        System.out.println();
    }

    // Main method to test
    public static void main(String[] args) {
        MiddleOfLinkedList solver = new MiddleOfLinkedList();

        // Example 1: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(3);
        head1.next.next.next = new ListNode(4);
        head1.next.next.next.next = new ListNode(5);

        ListNode mid1 = solver.middleNode(head1);
        System.out.print("Middle node of list 1: ");
        solver.printList(mid1); // Output: 3 4 5

        // Example 2: 1 -> 2 -> 3 -> 4 -> 5 -> 6
        ListNode head2 = new ListNode(1);
        head2.next = new ListNode(2);
        head2.next.next = new ListNode(3);
        head2.next.next.next = new ListNode(4);
        head2.next.next.next.next = new ListNode(5);
        head2.next.next.next.next.next = new ListNode(6);

        ListNode mid2 = solver.middleNode(head2);
        System.out.print("Middle node of list 2: ");
        solver.printList(mid2); // Output: 4 5 6
    }
}