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
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0)
            return null;

        // create priority queue minHeap in ascending order and compare their values
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>((a, b) -> a.val - b.val);

        // add the first element of each lists as the lists are sorted and they are the
        // minimum values of the lists
        for (ListNode node : lists) {
            if (node != null)
                minHeap.offer(node);
        }

        ListNode result = new ListNode(0);
        ListNode curr = result;

        while (!minHeap.isEmpty()) {
            // delete the min element from minHeap
            ListNode minNode = minHeap.poll();

            // add the node to result
            curr.next = minNode;
            curr = minNode;
            // also can us curr = curr.next as consistent practice

            // add the next element to the minHeap of the corresponding array if it exist
            if (minNode.next != null) {
                minHeap.offer(minNode.next);
            }
        }
        return result.next; // coz 1st element is default node of value = 0
    }
}