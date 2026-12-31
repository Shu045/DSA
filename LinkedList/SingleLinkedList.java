public class SingleLinkedList{

  class Node{
    int data;
    Node next;

    Node(int data){
      this.data = data;
      this.next = null;
    }
  }


  Node head;

  void traverse(){
    Node tmp = head;

    while (tmp != null){
      System.out.print(tmp.data + " -> ");
      tmp = tmp.next;
    }
    System.out.print("NULL");

  }

  void insertAtBeginning(int data){
    Node newNode = new Node(data);

    newNode.next = head;
    head = newNode;
  }


  void insertAtEnd(int data){
    Node newNode = new Node(data);

    if (head == null){
      head = newNode;
      return;
    }
    
    Node tmp = head;
    while (tmp.next != null){
      tmp = tmp.next;
    }

    tmp.next = newNode;
  }


  void deleteAtStart(){
    if (head == null){
      System.out.println("List is empty");
      return;
    }

    head = head.next;
  }

  void deleteAtEnd(){
    if (head == null){
      System.out.println("List is empty");
      return;
    }

    if (head.next == null){
      head = null;
      return;
    }

    Node tmp = head;

    while (tmp.next.next != null){
      tmp = tmp.next;
    }

    tmp.next = null;

  }

  public static void main(String[] args){
    SingleLinkedList ll = new SingleLinkedList();

    ll.insertAtBeginning(30);
    ll.insertAtBeginning(20);
    ll.insertAtBeginning(10);

    System.out.println("\nBefore");
    ll.traverse();

    ll.deleteAtEnd();

    System.out.println("\nAfter");
    ll.traverse();
  }

}
