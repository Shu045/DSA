class DoublyLinkedList{

  class Node{
    int data;
    Node prev;
    Node next;

    Node(int data){
      this.data = data;
      this.prev = null;
      this.next = null;
    }
  }

  Node head;


  void traverseStartToEnd(){
    Node tmp = head;

    while (tmp != null){
      System.out.print(tmp.data + " -> ");
      tmp = tmp.next;
    }

    System.out.print("NULL\n");
  }

  void traverseEndToStart(){

    if (head == null){
      System.out.println("Empty list");
      return;
   
    }

    Node tmp = head;

    while (tmp.next != null){
      tmp = tmp.next;
    }

    while (tmp.prev != null){
      System.out.print(tmp.data + " -> ");
      tmp = tmp.prev;
    }

    System.out.print("NULL\n");
  }

  void insertAtStart(int data){
    Node newNode = new Node(data);

    if (head == null){
      head = newNode;
      return;
    }

    if (head.next != null){

    }

    newNode.next = head;
    head = newNode;

  }


  public static void main(String[] args){
   DoublyLinkedList ll = new DoublyLinkedList();

   System.out.println("\nBefore");
    ll.traverseStartToEnd();

    ll.insertAtStart(30);
    ll.insertAtStart(20);
    ll.insertAtStart(10);

    System.out.println("\nAfter");
    ll.traverseEndToStart();

  }

}
