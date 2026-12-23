// 23. Merge k Sorted Lists

// You are given an array of k linked-lists lists, each linked-list is sorted in ascending order.

// Merge all the linked-lists into one sorted linked-list and return it.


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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists == null || lists.length == 0) return null;
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.val, b.val)
        );

        for(ListNode head : lists) {
            if(head != null) minHeap.offer(head);
        }

        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;

        while(!minHeap.isEmpty()){
            ListNode node = minHeap.poll();
            temp.next = node;
            temp = temp.next;
            if(node.next != null) {
                minHeap.offer(node.next);
            }
        }

        return dummy.next;
    }
}