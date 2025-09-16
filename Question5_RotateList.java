public class Question5_RotateList {
    
    static class ListNode {
        String value;
        ListNode next;
        
        ListNode(String value) {
            this.value = value;
            this.next = null;
        }
    }
    
    public static ListNode rotateList(ListNode head, int n) {
        if (head == null || head.next == null || n == 0) {
            return head;
        }
        
        // Find length and tail
        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }
        
        // Calculate effective rotation
        n = n % length;
        if (n == 0) {
            return head;
        }
        
        // Find new tail (length - n - 1 steps from head)
        ListNode newTail = head;
        for (int i = 0; i < length - n - 1; i++) {
            newTail = newTail.next;
        }
        
        // Rotate the list
        ListNode newHead = newTail.next;
        newTail.next = null;
        tail.next = head;
        
        return newHead;
    }
    
    // Helper method to create list from array
    public static ListNode createList(String[] values) {
        if (values == null || values.length == 0) {
            return null;
        }
        
        ListNode head = new ListNode(values[0]);
        ListNode current = head;
        
        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }
        
        return head;
    }
    
    // Helper method to print list
    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.value + (current.next != null ? "->" : "->null"));
            current = current.next;
        }
        System.out.println();
    }
    
    // Test cases
    public static void main(String[] args) {
        String[] values = {"ID_A01", "ID_A02", "ID_A03", "ID_A04", "ID_A05", "ID_A06"};
        ListNode head = createList(values);
        
        System.out.println("Original list:");
        printList(head);
        
        ListNode rotated = rotateList(head, 2);
        System.out.println("Rotated by 2:");
        printList(rotated); // Should be: ID_A05->ID_A06->ID_A01->ID_A02->ID_A03->ID_A04->null
        
        ListNode test2 = createList(new String[]{"A", "B", "C"});
        System.out.println("Test 2 - Rotate by 1:");
        printList(rotateList(test2, 1)); // Should be: C->A->B->null
        
        ListNode test3 = createList(new String[]{"X", "Y"});
        System.out.println("Test 3 - Rotate by 3:");
        printList(rotateList(test3, 3)); // Should be: Y->X->null (equivalent to rotate by 1)
    }
}