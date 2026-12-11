class LinkedList {
    class Node {
        int val;
        Node next;

        Node() {
            next = null;
        }
        Node(int num) {
            val = num;
            next = null;
        }
    }
    Node head;

    public LinkedList() {
        head = new Node();
    }

    public int get(int index) {
        int i =0;
        Node curr = head.next;
        while (i < index) {
            if (curr == null)
                return -1;
            curr = curr.next;
            i++;
        }
        if(curr == null) return -1;
        return curr.val;
    }

    public void insertHead(int val) {
        Node newNode = new Node(val);
        newNode.next = head.next;
        head.next = newNode;
    }

    public void insertTail(int val) {
        Node curr = head;
        while (curr.next!= null) curr = curr.next;
        Node newNode = new Node(val);
        curr.next = newNode;
    }

    public boolean remove(int index) {
        if(index < 0 || head.next==null) return false;
        if(index==0){
            head.next=head.next.next;
            return true;
        }
        int i = 0;
        Node curr = head.next;
        while (i < index-1) {
            if (curr == null)
                return false;
            curr = curr.next;
            i++;
        }

            if(curr==null||curr.next==null) return false;
        curr.next=curr.next.next;
        return true;

    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> res = new ArrayList<>();
        Node curr=head.next;
        while(curr!=null){
            res.add(curr.val);
            curr=curr.next;
        }
        return res;
    }
}
