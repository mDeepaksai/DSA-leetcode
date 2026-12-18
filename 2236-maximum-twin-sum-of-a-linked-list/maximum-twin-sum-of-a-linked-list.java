
class Solution {
    public int pairSum(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;

        // Find middle
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        // Reverse second half
        ListNode prev=null;
        while(slow!=null){
            ListNode next=slow.next;
            slow.next=prev;
            prev=slow;
            slow=next;
        }

        // Calculate maximum twin sum
        slow=head;
        int max=0;

        while(prev!=null){
            int sum=slow.val+prev.val;
            max=Math.max(sum,max);
            slow=slow.next;
            prev=prev.next;
        }

        return max;
    }
}
