package lk.dilans.app.dsaassignment.task3_musicapp;

public class RecentSongPlayer {

    private final int capacity = 10;
    private int front;
    private int rear;
    private int size;
    private final String[] songs;

    public RecentSongPlayer() {
        songs = new String[capacity];
        front = -1;
        rear = -1;
    }

    public boolean isFull() {
        return (rear + 1) % capacity == front;
    }

    public boolean isEmpty() {
        return front == -1;
    }

    public void enqueue(String song) {
        if (song == null) {
            throw new RuntimeException("Song not available");
        }

        if (isFull()) {
            dequeue();
        }

        if (front == -1) {
            front = 0;
        }

        // Circular increment - rear
        rear = (rear + 1) % capacity;
        songs[rear] = song;
        size++;
    }

    // Remove oldest
    private String dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }

        String song = songs[front];

        if (front == rear) {
            front = rear = -1;
        } else {
            // Circular increment - front
            front = (front + 1) % capacity;
        }

        size--;
        return song;
    }

    public String peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return songs[front];
    }

    public int size() {
        return size;
    }

    public String getMostRecent() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        return songs[rear];
    }

    @Override
    public String toString() {
        StringBuilder out = new StringBuilder("User Recently Played: \n");

        if (isEmpty()) {
            out.append("No songs");
        } else {

            int index = rear;
            int songCount = size;

            for (int count = 0; count < size; count++) {
                out.append("Song ").append(songCount--).append(": \"")
                        .append(songs[index]).append("\"\n");

                index = (index - 1 + capacity) % capacity;
            }
        }
        return out.toString();
    }
}
