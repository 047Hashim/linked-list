// Singly Circular Linked List implementation
package core;
import nodes.SinglyNode;

public class MySinglyCircularLinkedList{
    public  SinglyNode head;
    public  SinglyNode tail;
    public int size;

    public void addFirst(int data){
        SinglyNode newNode=new SinglyNode(data);
        size++;
        if(head==null){
            head=tail=newNode;
            tail.next=head;
            return;
        }
        newNode.next=head;
        head=newNode;
        tail.next=head;
    }

    public void addLast(int data){
        SinglyNode newNode=new SinglyNode(data);
        size++;
        if(head==null){
            head=tail=newNode;
            tail.next=head;
            return;
        }
        tail.next=newNode;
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
        SinglyNode temp=head;
        int i=0;
        while(i<idx-1){
            temp=temp.next;
            i++;
        }
        SinglyNode newNode=new SinglyNode(data);
        size++;
        newNode.next=temp.next;
        temp.next=newNode;
    }

    public int removeFirst(){
        if(head==null){
            System.out.println("List is empty");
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
        tail.next=head;
        return val;
    }

    public int removeLast(){
        if(head==null){
            System.out.println("List is empty");
            return Integer.MIN_VALUE;
        }
        if(head.next==null){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        SinglyNode prev=head;
        while (prev.next!=tail) {
            prev=prev.next;  
        }
        int val=tail.data;
        tail=prev;
        tail.next=head;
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
        SinglyNode prev=head;
        while (i<idx-1) { 
            prev=prev.next;
            i++;
        }
        int val=prev.next.data;
        prev.next=prev.next.next;
        size--;
        return val;
    }

    public int iterativeSearch(int key){
        if(head==null){
            return -1;
        }
        int idx=0;
        SinglyNode temp=head;
        while(idx<size){
            if(key==temp.data){
                return idx;
            }
            temp=temp.next;
            idx++;
        }
        return -1;
    }

    public void print(){
    if(head == null){
        System.out.println("List is empty");
        return;
    }

    SinglyNode temp = head;

    do{
        System.out.print(temp.data + " --> ");
        temp = temp.next;
    }while(temp != head);

    System.out.println("(head)");
}
   

    public static void main(String[] args) {
        MySinglyCircularLinkedList ll=new MySinglyCircularLinkedList();
        ll.addFirst(2);
        ll.addFirst(1);
        ll.addLast(3);
        ll.add(3, 4);
        ll.addLast(5);
        ll.print();
        System.out.println("Afer removeFirst method:  ");
        ll.removeFirst();
        ll.print();
        System.out.println("After removeLast method: ");
        ll.removeLast();
        ll.print();
        System.out.println("Afer remove at idx 1:");
        ll.remove(1);
        ll.print();
    }

}