package org.example;

public class WithFori {
     static void main(String[] args) {
        String [] name= {"Akdan","Aizada","Aman"};
        for( int i=0; i<name.length; i++ ) {

            System.out.println(name[i]);
            for( int j=5; j>0; j--) {
                System.out.println(name[j]);
            }
        }
    }
}
