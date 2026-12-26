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
    public ListNode reverseList(ListNode head) {
        ListNode temp = head;
        ListNode pre = null;
        while(temp!=null){
            ListNode nextNode = temp.next;//save next
            temp.next= pre;//change current to prev pointing
            pre = temp;//prev comes ahead means temp
            temp = nextNode;// temp goes ahead to temp.next
        }
        return pre;
    }
}
