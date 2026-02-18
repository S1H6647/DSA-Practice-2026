package new_solutions;

import java.util.PriorityQueue;

public class SortLinkedLists {

    static void main() {
        ListNode l1 = build(new int[]{1, 4, 7});
        ListNode l2 = build(new int[]{2, 5, 8});
        ListNode l3 = build(new int[]{3, 6, 9});

        ListNode[] lists = {l1, l2, l3};

        ListNode result = mergeKLists(lists);

        print(result);
    }

    static ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;

        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));

        for (ListNode head : lists) {
            if (head != null) pq.offer(head);
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (!pq.isEmpty()) {
            ListNode node = pq.poll();
            tail.next = node;
            tail = tail.next;

            if (node.next != null) pq.offer(node.next);
        }

        tail.next = null; // optional safety
        return dummy.next;
    }

    // Helper: create list from array
    static ListNode build(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for (int v : arr) {
            cur.next = new ListNode(v);
            cur = cur.next;
        }
        return dummy.next;
    }

    // Helper: print list
    static void print(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }
}

