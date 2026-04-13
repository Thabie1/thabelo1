/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject;
import java.util.Scanner;
/**
 *
 * @author thabelo
 */
public class Mavenproject {

    public static void main(String[] args) {
        //create a scanner object to read the user's input
        Scanner input = new Scanner(System.in);
        //Welcome message 
        System.out.println("WELCOME TO CHAT APP REGISTRATION---: ");
        // capture Username 
        System.out.print("Enter Username:");
        String user =input.nextLine();
        //capture Password
        System.out.println("Enter Password:");
        String pass=input.nextLine();
        //capture personal details
        System.out.print("Enter First Name: ");
        String FName =input.nextLine();
        System.out.print("Enter Last Name:");
        String LName = input.nextLine();
        //capture Cell Number
        System.out.print("Enter Cell Number(with international code,e.g,+27):");
        String cell = input.nextLine();
        //Run Registration and Display MEssages
        //This calls the method in your login class and prints the results
      System.out.println("Hello World!: " + user);
        System .out.println(pass);
        System .out.println(FName);
        System .out.println(LName); 
        System.out.println(cell);   
 }
}
