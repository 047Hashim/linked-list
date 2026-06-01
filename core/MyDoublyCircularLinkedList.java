// Doubly Circular Linked List implementation
package core;
import nodes.DoublyNode;

public class MyDoublyCircularLinkedList {
    public DoublyNode head;
    public DoublyNode tail;
    public int size;

    public void addFirst(int data){
        DoublyNode newNode=new DoublyNode(data);
        size++;
        if(head==null){
            head=tail=newNode;
            tail.next=head;
            head.prev=tail;
            return;
        }
        newNode.next=head;
        head.prev=newNode;
        head=newNode;
        head.prev=tail;
        tail.next=head;
    }

    public void addLast(int data){
        DoublyNode newNode=new DoublyNode(data);
        size++;
        if(head==null){
            head=tail=newNode;
            tail.next=head;
            head.prev=tail;
            return;
        }
        tail.next=newNode;
        newNode.prev=tail;
        tail=newNode;
        tail.next=head;
    }

    public void add(int idx, int data){
           if (idx < 0 || idx > size) {
       throw new IndexOutOfBoundsException("Invalid index");
    }

        if(idx==0){
            addFirst(data);
            return;
        }
        if(idx==size){
            addLast(data);
            return;
        }
        DoublyNode newNode=new DoublyNode(data);
        size++;
        int i=0;
        DoublyNode temp=head;
        while(i<idx-1){
            temp=temp.next;
            i++;
        }
        newNode.next=temp.next;
        temp.next.prev=newNode;
        newNode.prev=temp;
        temp.next=newNode;
    }

    public int removeFirst(){
        if(head==null){
            System.out.println("List is empty!");
            return Integer.MIN_VALUE;
        }
        
        if(head.next==null){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }

        int val=head.data;
        head=head.next;
        size--;
        head.prev=tail;
        tail.next=head;
        return val;
    }

    public int removeLast(){
         if(head==null){
            System.out.println("List is empty!");
            return Integer.MIN_VALUE;
        }

        if(head.next==null){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        int val=tail.data;
        tail=tail.prev;
        tail.next=head;
        head.prev=tail;
        size--;
        return val;
    }

    public int remove(int idx){
        if (idx < 0 || idx >= size) {
    throw new IndexOutOfBoundsException("Invalid index");
}
        if(idx==0){
            return removeFirst();
        }
        if(idx==size-1){
            return removeLast();
        }
        int i=0;
        DoublyNode prev=head;
        while(i<idx-1){
            prev=prev.next;
            i++;
        }
        int val=prev.next.data;
        prev.next.next.prev=prev;
        prev.next=prev.next.next;
        size--;
        return val;
    }

     public int iterativeSearch(int key){
        if(head==null){
            return -1;
        }
        int i=0;
        DoublyNode temp=head;
        while(i<size){
            if(temp.data==key){
                return i;
            }
            temp=temp.next;
            i++;
        }
        return -1;
    }

 public void print() {
    if (head == null) {
        System.out.println("List is empty");
        return;
    }

    DoublyNode temp = head;
    
    do {
        System.out.print(temp.data + " <--> ");
        temp = temp.next;
    } while (temp != head);

    System.out.println("head");
}


    public static void main(String[] args) {

        MyDoublyCircularLinkedList ll=new MyDoublyCircularLinkedList();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.add(3, 4);
        ll.addLast(5);
        ll.print();        
    }
}
