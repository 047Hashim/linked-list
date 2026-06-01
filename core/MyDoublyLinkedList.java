// Doubly Linked List implementation with basic operations
package core;
import nodes.DoublyNode;
public class MyDoublyLinkedList {
    public DoublyNode head;
    public DoublyNode tail;
    public int size;

     public void addFirst(int data){
    DoublyNode newNode = new DoublyNode(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
       newNode.next=head;
       head.prev=newNode;
       head=newNode;
    }

      public void addLast(int data){
          DoublyNode newNode = new DoublyNode(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        newNode.prev=tail;
        tail=newNode;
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
        int i=0;
        DoublyNode temp=head;
        while (i<idx-1) { 
            temp=temp.next;
            i++;
        }
        DoublyNode newNode = new DoublyNode(data);
        size++;
        newNode.next=temp.next;
        newNode.prev=temp;
        temp.next.prev=newNode;
        temp.next=newNode;

    }

    public int removeFirst(){
        if(head==null){
            System.out.println("Linked List is empty!");
            return Integer.MIN_VALUE;
        }else if(head.next==null){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        int val=head.data;
        head=head.next;
        head.prev=null;
        size--;
        return val;
    }

    public int removeLast(){
        if(head==null){
            System.out.println("Linked List is empty!");
            return Integer.MIN_VALUE;
        }else if(head.next==null){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        int val=tail.data;
        tail=tail.prev;
        tail.next=null;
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

    public void reverse(){
        DoublyNode curr=tail=head;
        DoublyNode prev=null;
        DoublyNode next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            curr.prev=next;

            prev=curr;
            curr=next;
        }
        head=prev;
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


        public void print(){
        DoublyNode temp=head;
            System.out.print("null <--> ");
        while(temp!=null){
            System.out.print(temp.data+" <--> ");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public static void main(String args[]){
        MyDoublyLinkedList ll=new MyDoublyLinkedList();
        ll.addFirst(1);
        ll.addLast(2);
        ll.addFirst(0);
        ll.addLast(9);
        ll.addLast(4);   
        System.out.println("Original LL");
        ll.print();  
        System.out.println("After removeFirst method: "+ll.removeFirst());
        ll.print();

        System.out.println("After removeLast method: "+ll.removeLast());
        ll.print();

        ll.reverse();
        System.out.println("Afer reverse method: ");
        ll.print();

        System.out.println("Size: "+ll.size);


    }
}
