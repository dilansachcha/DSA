package lk.jiat.app.newdsaarray;

public class Main {
    public static void main(String[] args){
        MyArray myArray = new MyArray(5);

        myArray.add(10);
        myArray.add(20);
        myArray.add(30);
        myArray.add(40);
        myArray.add(50);
        System.out.println("Output1 : " + myArray.toString());

        //myArray.add(60, 2);
        System.out.println("Output2 : " + myArray.toString());

        int index = myArray.find(20);
        System.out.println("Output3 : " + index);

        myArray.remove(30);
        System.out.println("Output4 : " + myArray.toString());
    }
}
