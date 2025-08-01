package com.venu;

public class CustomQueue {
    private int[] queue;
    private final static int DEFAULT_SIZE =10;
    int end = 0;

    public CustomQueue(){
        this(DEFAULT_SIZE);
    }
    public CustomQueue(int size){
        this.queue = new int[size];
    }
    public boolean isFull() {
        return end == queue.length;
    }

    public boolean isEmpty(){
        return end == 0;
    }

    public boolean insert(int item){
        if(isFull()) return false;
        queue[end++] = item;
        return true;
    }

    public int remove() throws Exception{
        if(isEmpty()) throw new Exception("Empty");
        int removed = queue[0];
        for (int i = 0; i < end; i++) {
            queue[i-1]=queue[i];
        }
        end--;
        return removed;
    }

    public int front () throws Exception{
        if(isEmpty()) throw new Exception("Empty");
        return queue[0];
    }

    public void display() throws Exception{
        if(isEmpty()) throw new Exception("Empty");
        for (int i = 0; i < end; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println("END");
    }
}