public class MyList {
    Node head, tail;

    public MyList(){
        head=tail=null;
    }
    public boolean isEmpty(){
        return head==null;
    }
    public void add(int x){
        Node q=new Node(x);
        if(isEmpty()){
            head=tail=q;
        }else{
            tail.next=q;//
            tail=q;
        }
    }
    public void deleteFirst(){
        if(isEmpty()){
            System.out.println("Empty list, nothing to delete");
            return;
        }
        else{
         if(head!=tail){
             head=head.next;
         }
         else{
             head=tail=null;
         }
        }
    }
    public void deleteLast(){
        if (head==null){
            System.out.println("Empty list, cant delete");
            return;
        }
        if (head.next==null){
            head=null;
            return;
        }
        Node previous=null;
        Node temp=head;

        while(temp.next!=null){
            previous=temp;
            temp=temp.next;
        }

        previous.next=null;
    }
    public void traverse(){
        Node p = head;
        while (p!=null){
            System.out.println(p.info);
            p=p.next;
        }
    }
}
