class MyLinkedList {
        static class Node{
            int data;
            Node next;

            Node(int data){
                this.data = data;
                this.next = null;
            }
        }
        private Node head;
        private Node tail;
        private int size;

        public MyLinkedList(){
            this.head = null;
            this.tail = null;
            this.size = 0;
        }
    
    public int get(int index) {
        if(index < 0 || index >= size){
            return -1;
        }
        Node temp = head;
        for(int i=0; i < index; i++){
            temp = temp.next;
        }
        return temp.data;
    }
    
    public void addAtHead(int val) {
        Node newNode = new Node(val);
        if(head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
        size++;
        return;
    }
    
    public void addAtTail(int val) {
        Node newNode = new Node(val);
        if(head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            tail.next = newNode;
            tail = newNode;
        }
        size++;
        return;
    }
    
    public void addAtIndex(int index, int val) {
        if(index < 0 || index > size){
            return;
        }
        if(index == 0){
            addAtHead(val);
            return;
        }
        if(index == size){
            addAtTail(val);
            return;
        }
        Node temp = head;
        for(int i = 0;i < index-1;i++){
            temp = temp.next;
        }
        Node newNode = new Node(val);
        newNode.next = temp.next;
        temp.next = newNode;
        size++;
        return;
    }
    
    public void deleteAtIndex(int index) {
        if(index < 0 || index >= size){
            return;
        }
        if(head == tail){
            head = null;
            tail = null;
            size = 0;
            return;
        }
        if(index == 0){
            head = head.next;
            size--;
            return;
        }       
        if(index == size-1){
            Node temp = head;
            for(int i = 0;i < size-2; i++){
                temp = temp.next;
            }
            temp.next = null;
            tail = temp;
            size--;
            return;
        }
        else{
            Node temp = head;
            for(int i = 0;i < index-1;i++){
                temp = temp.next;
            }
            Node prev = temp.next;
            temp.next = prev.next;
            prev.next = null;
            size--;
            return;
        }
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */