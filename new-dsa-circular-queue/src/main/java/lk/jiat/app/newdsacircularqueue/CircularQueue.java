package lk.jiat.app.newdsacircularqueue;

public class CircularQueue {
    private int capacity;
    private int front;
    private int rear;
    private int size;
    private int[] items;

    public CircularQueue(int capacity){
        this.capacity = capacity;
        items = new int[capacity];
        front = rear = -1;
    }

    public boolean isFull(){
        return (rear + 1) % capacity == front;
    }

    public boolean isEmpty(){
        return front == -1;
    }

    public void enqueue(int item){
        if(isFull()){
            throw new RuntimeException("Queue is full");
        }

        if(front == -1){
            front = 0;
        }

        rear = (rear + 1) % capacity; // <- aththatama circular wenne metanin. example ekak widihata capacity eka "10"k nam, den "rear" eka inne "9" wala kiyala hituwot, etakota [(9 + 1) % 10 => 0] wena nisa apita lassanata "0" ekata "rear" pointer eka yawanna puluwan. hebey "rear" eka den inne "capacity" ekata aduwennam (ex: 7) -> [(7 + 1) % 10 = 8] kiyala lassanata enawa. api me (% - modular) dana nisa tamay "capacity" eken pita paninne netuwa circle ekaka index eka yanne.
        items[rear] = item; // uda line eken api "rear" eka update karapu nisa metana kelinma "rear" kiyala danna puluwan.
        size++;
    }

    public int dequeue(){
        if(isEmpty()){
            throw new RuntimeException("Queue is empty");
        }

        int item = items[front];

        if(front == rear){
            front = rear = -1;

        }else{
            front = (front + 1) % capacity; // <- capacity eken pita paninne netuwa circular eke yanna one nisa tamay "% - modular" use karanne.
        }

        size--;
        return  item;
    }

    public int peek(){
        if(isEmpty()){
            throw new RuntimeException("Queue is empty");
        }

        return items[front];
    }

    public int size(){
        return size;
    }

    @Override
    public String toString(){
        StringBuilder out = new StringBuilder("["); // <- api "StringBuilder" use karanna one mokada, "normal string" use karanawa kiyanne under layer data structure eke tiyenne "char arrays", etakota string "concat" wage karaddi "time complexity" eka godak wedi wenna puluwan mokada array ekatu karala aluten arrays apita hadannama wenawa.

        for(int i = front; i != rear; i = (i + 1) % capacity){ // <- metana "i++", "i--" wennama one kiyala ekek ne. metana wenna one ape variable ekata change ekak tamay wenna one.
            out.append(items[i]);
            out.append(", ");
        }

        out.append(items[rear]).append("]"); // for loop ekedi "% - modular" use karala "i" variable eka "rear" ekata asmana wenakam tama weda karanne. etakota loop eken "rear" eka add wenne nee ne eka nisay api loop eken passe "rear" eke value eka add karala "]" add karanne.

        return out.toString();
    }
}
