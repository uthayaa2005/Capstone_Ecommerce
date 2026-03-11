package org.example.application;

import java.util.Scanner;

import static org.example.application.Product.showProduct;
import static org.example.application.User.login;
import static org.example.application.cart.addToCart;
import static org.example.application.cart.viewCart;

public class Ecommerce {


            public static void main(String[] args) {

                if(login()){
                    System.out.println("login successful");
                    System.out.println("Welcome to shopping");
                    menu();
                }else{
                    System.out.println("login unsuccessful");
                }

            }

            public static void menu() {
                while (true) {

                    System.out.println("1. View products");
                    System.out.println("2. add to cart");
                    System.out.println("3. view cart");
                    System.out.println("4. exit");


                    System.out.println("Select an option:");
                    Scanner sc = new Scanner(System.in);
                    int option = sc.nextInt();
                    switch (option) {
                        case 1:
                            showProduct();
                            break;
                            case 2:
                                addToCart();
                                break;
                                case 3:
                                    viewCart();
                                    break;
                                    case 4:
                                        System.out.println("thank you");
                                        return;

                    }
                }
            }
        }

