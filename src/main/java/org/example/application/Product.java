package org.example.application;

import java.io.BufferedReader;
import java.io.FileReader;

public class Product {

    public static void showProduct(){

        System.out.println("Products details");

        try{
            BufferedReader br = new BufferedReader(new FileReader("products.txt"));
            String line;

             System.out.println("id\tname\t\tprice");

            while ((line = br.readLine()) != null){
                String[] data=line.split(",");
                String id = data[0];
                String name = data[1];
                String price = data[2];

                System.out.println(id + "\t" + name + "\t\t" + price);
            }
        }catch(Exception e){
            System.out.println(e);
        }
    }

}
