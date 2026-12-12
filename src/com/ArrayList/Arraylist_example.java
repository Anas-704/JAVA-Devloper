package com.ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Arraylist_example {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter the size of ArrayList : ");
        int n = in.nextInt();

        ArrayList<Integer> list = new ArrayList(n);
//        list.add(23); list.add(19); list.add(17); list.add(13);
//        System.out.println(list);

//        list.contains(19);
//        list.set(0,31);
//        list.size();
//        System.out.println(list);

        System.out.println("Enter elements in ArrayList : ");
        for(int i =0; i<n; i++) {
            list.add(in.nextInt());
        }
        for (int i =0; i<n; i++){
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
        System.out.println(list);


    }
}
