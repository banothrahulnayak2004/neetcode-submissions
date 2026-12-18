class Solution {
public void reorderList(ListNode head){
if(head==null||head.next==null) return;
ListNode slow=head,fast=head;
while(fast.next!=null&&fast.next.next!=null){
slow=slow.next;
fast=fast.next.next;
}
ListNode second=slow.next;
slow.next=null;
ListNode prev=null;
while(second!=null){
ListNode next=second.next;
second.next=prev;
prev=second;
second=next;
}
ListNode first=head;
while(prev!=null){
ListNode t1=first.next,t2=prev.next;
first.next=prev;
prev.next=t1;
first=t1;
prev=t2;
}
}
}