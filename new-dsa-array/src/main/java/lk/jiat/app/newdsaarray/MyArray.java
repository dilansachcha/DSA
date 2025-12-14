package lk.jiat.app.newdsaarray;

import java.util.Arrays;

public class MyArray {
    private int[] data;
    private int size;
    private int capacity;

    public MyArray(int capacity){
        this.capacity = capacity;
        data = new int[capacity];
    }

    // Add
    public void add(int value){
        if(size < capacity){
            data[size++] = value;

        }else{
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    // Add by index
    public void add(int value, int index){
        if(index >= 0 && index <= size && size < capacity){
            for(int i = size; i > index; i--){ // <- api array eka read karanne backward ekata. mokada [1, 2, 3, 4, _, _] mehema tibbot api "4" kalin ekaka idala read karagena ena nisa den ekata kalin eka den slot ekata daaddi wenne ara shift karana process ekama tamay. etakota loop eka antimata nawatinne api kiyana "index" eken[1, 2, 3, _, 4, _]. den sift karagena apu nisa den "_" histenak set wela tiyenne. ekanisa pahasuwen den apita ona "value" eka etanata danna puluwan.
                data[i] = data[i - 1];
            }

            data[index] = value;
            size++;

        }else{
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    // Find
    public int find(int value){
        for(int i = 0; i < size; i++){
            if(data[i] == value){
                return i;
            }
        }

        return -1;
    }

    // Delete
    public void remove(int value){
        int index = find(value);

        if(index == -1){
            throw new IllegalArgumentException("Value not in the array");
        }

        for(int i = index; i < (size - 1); i++){
            data[i] = data[i + 1];
        }

        //size--;
        data[--size] = 0;
    }

    @Override
    public String toString(){
        String out = "[";

        for(int i = 0; i < size; i++){
            out += data[i];

            if(i == (size - 1)){
                out += "]";

            }else{
                out += ", ";
            }
        }

        return out;
    }
}
