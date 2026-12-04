package DSA.StriversSdeSheet;


/**
 * Definition for singly-linked list.
 * public class ListNode {
 * int val;
 * ListNode next;
 * ListNode() {}
 * ListNode(int val) { this.val = val; }
 * ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class ListNode {
    int val;
    ListNode next;
    ListNode() {
    }
    ListNode(int val) {
        this.val = val;
    }
    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class AddTwoNumbers {
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode();
        ListNode current = dummy;
        int carry = 0;
        while (l1!=null || l2!= null) {
            int temp = (l1!=null ? l1.val : 0 )+ (l2!=null ? l2.val : 0 ) + carry;
            carry = temp/10;
            temp= temp%10;

            current.next = new ListNode(temp);
            current = current.next;

            if (l1!=null)
                l1= l1.next;
            if (l2!=null)
                l2= l2.next;


            System.out.println("hello");
        }
        return dummy.next;
    }
//    Input: l1 = [2,4,3], l2 = [5,6,4]
//    342 + 465 = 807

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(3);

        ListNode l2 = new ListNode(5);
        l2.next = new ListNode(6);
        l2.next.next = new ListNode(4);

        ListNode res = addTwoNumbers(l1,l2);

        System.out.println(res);


    }
}
