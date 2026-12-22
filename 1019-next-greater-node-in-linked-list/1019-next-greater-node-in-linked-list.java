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
    public int[] nextLargerNodes(ListNode head) {
        List<Integer> list = new ArrayList<>();
        ListNode temp = head;
        
        while(temp != null){
            list.add(temp.val);
            temp = temp.next;
        }

        int n = list.size();
        int[] ans = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i=0 ; i<n ; i++){
            int curr = list.get(i);
            while(!stack.isEmpty() && (list.get(stack.peek()) < curr)){
                int idx = stack.pop();
                ans[idx] = curr;
            }

            stack.push(i);
        }

        return ans;
    }
}