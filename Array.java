package Array;

import java.util.Arrays;

public class Array {
    static void main() throws InterruptedException {

        //print normal
 //       String[] koko ={"koko", "momo"};
//        for (int i=0;i<koko.length;i++){
//            System.out.println(koko[i]);
//        }
//
//
//        for(String momo: koko){
//            System.out.println(momo);
//        }

        //print normal Array.Array
//        String[] momo= new String[3];
//        momo[0]="moka";
//        momo[1]="yoko";
//        momo[2]="kamo";
//
//        for (int i=0;i<momo.length;i++){
//            System.out.println(momo[i]);
//        }


        //delete Arr
//        int[] arr = {33,55,66,77,11};
//        int deleteArr =1;
//
//        for (int i=0;i<arr.length-1;i++){
//            if(i==deleteArr){
//
//            }
//
//        }


        //array --> loop
        //for-loop
//        for (int i = 0; i < 4; i++) {
//            System.out.println("i : " +i);
//        }

        //Array.Array String
//        String name = "kanchana, somalika , kokola, moroko";
//        for(int i=0; i<name.length();i++){
//            Thread.sleep(100);
//            System.out.println(name.charAt(i));
//        }

        //for-each
//        for (byte b : name.getBytes()) {
//            System.out.println();
//        }
        //shot number;
//        int [] number = {3,2,1,0};
//        for (int j=0;j<number.length;j++){
//            for (int i = 0; i < number.length-1; i++) {
//                if(number[i]>number[i+1]){
//                    int temp =number[i];
//                    number[i]=number[i+1];
//                    number[i+1]=temp;
//                }
//            }
//        }















        int[] number = {33,22,11};
        for(int a=0; a<number.length-1; a++){
            if(number[a]>number[a+1]){
                int swep = number[a];
                number[a]=number[a+1];
                number[a+1]=swep;
            }
            System.out.println(Arrays.toString(number));
        }





        //array 2D
        //int [row][cullumn]
//        int[][] data = {{3, 4, 5,}, {56, 7, 4}, {4, 2, 9}};
//        System.out.println(Arrays.deepToString(data));

//        String [][] data1 ={{"koko1", "koko2","koko3"},{"koko1", "koko2","koko3"},{"koko1", "koko2","koko3"},{"koko1", "koko2","koko3"},{"koko1", "koko2","koko3"}};
//        for (int i = 0; i < data1.length; i++) {
//            for (int j = 0; j < data1[i].length; j++) {
//                System.out.print(data1[i][j] +" | ");
//            }
//            System.out.println();
        //}
        //loop for each
//        String [][] data1 ={{"koko1", "koko2","koko3"},{"koko1", "koko2","koko3"},{"koko1", "koko2","koko3"},{"koko1", "koko2","koko3"},{"koko1", "koko2","koko3"}};
//        for(int i=0;i<da)



    }
}
