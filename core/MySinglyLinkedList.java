// Singly Linked List implementation with basic operations
package core;
import nodes.SinglyNode;

public class MySinglyLinkedList{
    public  SinglyNode head;
    public  SinglyNode tail;
    public int size;

    public void addFirst(int data){
        SinglyNode newNode=new SinglyNode(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
       newNode.next=head;
       head=newNode;
    }

    public void addLast(int data){
        SinglyNode newNode=new SinglyNode(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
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
        SinglyNode temp=head;
        int i=0;
        while(i<idx-1){
            i++;
            temp=temp.next;
        }
        SinglyNode newNode=new SinglyNode(data);
        size++;
        newNode.next=temp.next;
        temp.next=newNode;
    }

  
    public int removeFirst(){
        if(head==null){
            System.out.println("linked list is empty");
            return Integer.MIN_VALUE;
        }else if(head.next==null){
            int val=head.data;
             head=tail=null;
             size=0;
             return val;
        }
        int val=head.data;
        head=head.next;
        size--;
        return val;

    }

    public int removeLast(){
        if(head==null){
            System.out.println("linked list is empty");
            return Integer.MIN_VALUE;
        }else if(head.next==null){
            int val=head.data;
            head=tail=null;
            size=0;
            return val;
        }
        int i=0;
        SinglyNode prev=head;
        while(i<size-2){
            prev=prev.next;
            i++;
        }
        int val=prev.next.data;
        prev.next=null;
        size--;
        tail=prev;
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
        while(i<idx-1){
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

    public int findKey(SinglyNode head,int key){
        if(head==null){
            return -1;
        }
        if(head.data==key){
            return 0;
        }
       int idx= findKey(head.next, key);
       if(idx<0){
        return idx;
       }else{
        return idx+1;
       }
    }

    public int recursiveSearch(int key){
        return findKey(head,key);
    }

    public void reverse(){
        SinglyNode prev=null;
        SinglyNode curr=tail=head;
        SinglyNode next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        head=prev;
    }

// Removes nth node from end using size-based traversal
    public void deleteNthfromEnd(int n){
        if(size==n){
            head=head.next;
            return;
        }
        int i=1;
        SinglyNode prev=head;
        while(i<size-n){
            prev=prev.next;
            i++;
        }  
        prev.next=prev.next.next;
    }

      public void print(){
        SinglyNode temp=head;
        while(temp!=null){
            System.out.print(temp.data+" --> ");
            temp=temp.next;
        }
        System.out.println("null");
    }
   
    public static void main(String[] args) {
        MySinglyLinkedList ll=new MySinglyLinkedList();
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(2);
        ll.add(0, 1);
        ll.add(4, 1);
        ll.add(5, 9);
        ll.print();
        ll.remove(3);
        ll.print();
        System.out.print(ll.size);
        
    }
}