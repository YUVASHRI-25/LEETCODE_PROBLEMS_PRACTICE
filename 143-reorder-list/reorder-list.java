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
    public void reorderList(ListNode head) {
        if(head==null || head.next==null){
            return;
        }
        ListNode fast=head;
        ListNode slow=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next; // middle element finding
        }
        ListNode second=slow.next;
        slow.next=null; // disconnect from the left half, and right will be assigned to second
        ListNode prev=null;
        ListNode curr=second;
        while(curr!=null){
            ListNode nextNode=curr.next;
            curr.next=prev;
            prev=curr;
            curr=nextNode; // reversing the second half 
        }
        ListNode first=head;
        second=prev;
        while(second!=null){  // merging them alternatively
            ListNode fn=first.next; // fn and sn to preserve the reaming elements of left and right, to avoid loss of nodes
            ListNode sn=second.next;
            first.next=second;
            second.next=fn;
            first=fn;// to update the next pointer to the first and second variable, . fn and sn are already updted so they can be used to assign values to first and second.
            second=sn;
        }        
    }
}