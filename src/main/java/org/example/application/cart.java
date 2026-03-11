package org.example.application;

import java.io.*;
import java.util.Scanner;

import static org.example.application.Product.showProduct;

public class cart {

    public  static void viewCart(){
        try{
            BufferedReader br = new BufferedReader(new FileReader("cart.txt"));
            String line;

            while((line = br.readLine())!=null){
                String[] arr = line.split(",");

                System.out.println(arr[0]+"\t"+arr[1]+"\t\t"+arr[2]);
            }
           br.close();
        }catch(Exception e){
            System.out.println(e);
        }


    }
    public static void addToCart(){

        try{
         BufferedWriter bw = new BufferedWriter(new FileWriter("cart.txt"));
         BufferedReader br = new BufferedReader(new FileReader("products.txt"));

         String line;


         while((line=br.readLine())!=null){
             String[] data =   line.split(",");

             while(true){
                 Scanner sc = new Scanner(System.in);
                 int option = sc.nextInt();
                 showProduct();
                 switch(option){
                     case 1:
                         bw.write(data[0]+","+data[1]+","+data[2]+"\n");
                         System.out.println(data[1]+" added to cart");
                         break;
                         case 2:
                             bw.write(data[0]+","+data[1]+","+data[2]+"\n");
                             System.out.println(data[1]+" added to cart");
                             break;
                             case 3:
                                 bw.write(data[0]+","+data[1]+","+data[2]+"\n");
                                 System.out.println(data[1]+" added to cart");
                                 break;
                                 case 4:
                                     return;
                 }
             }
         }

    br.close();
    bw.close();

    }catch(Exception e){
        System.out.println(e);
        }
    }
}
