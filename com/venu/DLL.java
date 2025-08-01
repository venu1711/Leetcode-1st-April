package com.venu;

public class DLL {

    private Node head;
    private class Node{
        private int val;
        private Node next;
        private Node prev;

        public Node(int val){
            this.val=val;
        }

        public Node(int val, Node next,Node prev){
            this.val = val;
            this.next = next;
            this.prev = prev;
        }
    }

    public void display(){
        Node node = head;

        while(node!=null){
            System.out.print(node.val+"<->");
            node = node.next;
        }
        System.out.println("END");
    }

    public void insertFirst(int val){
        Node newNode = new Node(val);
        newNode.next = head;
        newNode.prev = null;
        if(head != null){
            head.prev = newNode;
        }
        head = newNode;

    }


    public void insertLast(int val){
        Node newNode = new Node(val);
        Node node = head;
        while(node.next!=null){
            node = node.next;
        }
        node.next = newNode;
        newNode.prev = node;
    }

    public void insert(int val,int index){
        Node node = head;
        Node newNode = new Node(val);
        int in = 0;
        while(head!=null || in<index){
            node = node.next;
            in++;
        }
        node.next.prev = newNode;
        newNode.next = node.next.next;
        node.prev = newNode;
        newNode.prev = node;
    }

    public void deleteFirst(){
        if(head.next!=null){
            head = head.next;
            head.prev = null;
        }
        head = null;
    }

    public void deleteLast(){
        Node node = head;
        while(node.next.next!=null){
            node = node.next;
        }
        node.next = null;
    }

    public void deleteIndex(int index){
        Node node = head;
        int count = 0;
        while(count<index-1 && node!=null){
            node = node.next;
            count++;
        }
        node.next.next.prev = node;
        node.next = node.next.next;
    }

    public void reverse(){
        Node node = head;
        while(node!=null){
            node = node.next;
        }

        while(node!=null){
            System.out.print(node.val + "->");
            node = node.prev;
        }
        System.out.println("START");
    }

    public static void main(String[] args) {
        DLL list = new DLL();
        list.insertFirst(1);
        list.insertFirst(2);
        list.insertFirst(3);
        list.insertFirst(4);
        list.display();
    }
}
