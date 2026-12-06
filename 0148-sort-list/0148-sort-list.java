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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
    ArrayList<Integer> arr = new ArrayList<>() ;
    ListNode temp = list1 ;
    while(temp!=null){
        arr.add(temp.val);
        temp = temp.next ;
    } 
    temp = list2 ;
    while(temp!=null){
        arr.add(temp.val);
        temp = temp.next ;
    }   
    Collections.sort(arr);
    ListNode dummy = new ListNode(-1);
    ListNode dummyHead = dummy ;
    for(int x : arr){
        dummy.next = new ListNode(x);
        dummy = dummy.next ;
    }
    return dummyHead.next ;
    }
    public ListNode findMiddle(ListNode head){
         ListNode slow = head ;
        ListNode fast = head ;
        while(fast.next!=null&&fast.next.next!=null){
            slow = slow.next ;
            fast = fast.next.next ;
        }
        ListNode prev = slow.next ;
        slow.next = null ;
        return prev ;
    }
    public ListNode sortList(ListNode head) {
    if(head==null||head.next==null) return head ;
    ListNode left = head ;
    ListNode right = findMiddle(head);
    left = sortList(left);
    right = sortList(right); 
    return mergeTwoLists(left,right);
    }
}