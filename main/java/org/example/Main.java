package org.example;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
int[] array=new int[5];  //*******************1111
// [0->1,0,0,0,0] по умолчанию здесь нули
        array[0]=1;
        array[1]=58;
        array[2]=23;
        array[3]=21;
        array[4]=22;
        System.out.println(array[0]);
        System.out.println(array[1]);
        System.out.println(array[2]);
        System.out.println(array[3]);
        System.out.println(array[4]);


        int[] array2={1,58,23,21,22}; //**********222
        System.out.println(array2[0]);
        System.out.println(array2[1]);
        System.out.println(array2[2]);
        System.out.println(array2[3]);
        System.out.println(array2[4]);


        String [] name=new String[3]; //***********33333
        name[0]="Akdan";
        name[1]="Aizada";
        name[2]="Aman";
         System.out.println(name[0]);

        String [] name2= {"Akdan","Aizada","Aman"};  //********44444
        System.out.println(name2[0]);
        System.out.println(name.length); //************** длина->3 имени поэтому
    }
}
