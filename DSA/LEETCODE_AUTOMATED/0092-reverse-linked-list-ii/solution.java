/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode[] reverse(ListNode node){
        ListNode cur = node;
        ListNode prev = null;
        while(cur != null){
            ListNode nextNode = cur.next;
            cur.next = prev;
            prev = cur;
            cur = nextNode;
        }
        return new ListNode[]{prev, node};
    }
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(left == right) return head;
        // find right & left heads 
        // fails 30/44 
        // int i = 1;
        // ListNode leftHead = head;
        // ListNode rightHead = head;
        // for(ListNode cur = head; cur != null; cur = cur.next){
        //     if(left == i+1) leftHead = cur;
        //     if(right == i) rightHead = cur;
        //     i++;
        // }
        // ListNode dummy1 = leftHead.next;
        // ListNode dummy2 = rightHead.next;
        // rightHead.next = null;
        
        // ListNode[] stEnd = reverse(dummy1);
        // leftHead.next = stEnd[0];
        // stEnd[1].next = dummy2;

        // return head;
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        ListNode prev = dummy;

        for(int i=1; i<left; i++) 
            prev = prev.next;
        
        ListNode cur = prev.next;

        for(int i=0; i<right-left; i++){ //rev
            ListNode nextNode = cur.next;
            cur.next = nextNode.next; // cur.next = prev;
            nextNode.next = prev.next;// prev = cur;
            prev.next = nextNode;// cur = nextNode;
        }

        return dummy.next;
    }
}
