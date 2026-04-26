/********
 * Project: LanguageTranslationQuiz
 * Programmer: Hasan Syed
 * Date: April 8th, 2026
 * Program: LanguageTranslationQuiz.java
 ********/

package languagetranslationquiz;
import java.util.Scanner;

public class LanguageTranslationQuiz {

    public static void main(String[] args) {

        // Setup of Scanners & variables
        Scanner scanN = new Scanner(System.in);
        Scanner scanS = new Scanner(System.in);
        
        String name;
        int choice;
        String answer1;
        String answer2;

        // Prints Intro for the Spanish quiz & Identifies user name
        System.out.println("Welcome to Slimy Hand's Spanish Translation Quiz!");
        System.out.println("The topic for this quiz is... Colours!");
        
        System.out.println("\nPlease type your name: ");
        name = scanS.nextLine();

        //Prints the menu options which allow for the indetification of the choice & leads to our 5 different cases
        System.out.println("\nChoose based on the following options (1-5):");
        System.out.println("1. Red");
        System.out.println("2. Blue");
        System.out.println("3. Yellow");
        System.out.println("4. Green");
        System.out.println("5. Purple");

        System.out.print("\nPlease enter the number corresponding to your choice: ");
        choice = scanN.nextInt();

                switch (choice) {

            case 1: //Code if the user chooses to translate red
                System.out.println("\nWhat is 'red' in Spanish?");
                answer1 = scanS.nextLine();

                if (answer1.equalsIgnoreCase("rojo")) {
                    System.out.println("\nYou answered correctly, " + name + "!");
                } 
                else {
                    System.out.println("\nWrong Answer... But you can have one more chance - the answer starts with 'r':");
                    answer2 = scanS.nextLine();

                    if (answer2.equalsIgnoreCase("rojo")) {
                        System.out.println("\nYou answered correctly, " + name + "! Great Job!");
                    } 
                    else {
                        System.out.println("\nSorry, " + name + ". The correct answer is 'rojo'. Keep practicing your Spanish!");
                    }
                }
                break;

            case 2: //Code if the user chooses to translate blue
                System.out.println("\nWhat is 'blue' in Spanish?");
                answer1 = scanS.nextLine();

                if (answer1.equalsIgnoreCase("azul")) {
                    System.out.println("\nYou answered correctly, " + name + "!");
                } 
                else {
                    System.out.println("\nWrong Answer... But you can have one more chance - the answer starts with 'a':");
                    answer2 = scanS.nextLine();

                    if (answer2.equalsIgnoreCase("azul")) {
                        System.out.println("\nYou answered correctly, " + name + "! Great Job!");
                    } 
                    else {
                        System.out.println("\nSorry, " + name + ". The correct answer is 'azul'. Keep practicing your Spanish!");
                    }
                }
                break;

            case 3: //Code if the user chooses to translate yellow
                System.out.println("\nWhat is 'yellow' in Spanish?");
                answer1 = scanS.nextLine();

                if (answer1.equalsIgnoreCase("amarillo")) {
                    System.out.println("\nYou answered correctly, " + name + "!");
                } 
                else {
                    System.out.println("\nWrong Answer... But you can have one more chance - the answer starts with 'a':");
                    answer2 = scanS.nextLine();

                    if (answer2.equalsIgnoreCase("amarillo")) {
                        System.out.println("\nYou answered correctly, " + name + "! Great Job!");
                    } 
                    else {
                        System.out.println("\nSorry, " + name + ". The correct answer is 'amarillo'. Keep practicing your Spanish!");
                    }
                }
                break;

            case 4: //Code if the user chooses to translate green
                System.out.println("\nWhat is 'green' in Spanish?");
                answer1 = scanS.nextLine();

                if (answer1.equalsIgnoreCase("verde")) {
                    System.out.println("\nYou answered correctly, " + name + "!");
                } 
                else {
                    System.out.println("\nWrong Answer... But you can have one more chance - the answer starts with 'v':");
                    answer2 = scanS.nextLine();

                    if (answer2.equalsIgnoreCase("verde")) {
                        System.out.println("\nYou answered correctly, " + name + "! Great Job!");
                    } 
                    else {
                        System.out.println("\nSorry, " + name + ". The correct answer is 'verde'. Keep practicing your Spanish!");
                    }
                }
                break;

            case 5: //Code if the user chooses to translate purple
                System.out.println("\nWhat is 'purple' in Spanish?");
                answer1 = scanS.nextLine();

                if (answer1.equalsIgnoreCase("morado")) {
                    System.out.println("\nYou answered correctly, " + name + "!");
                } 
                else {
                    System.out.println("\nWrong Answer... But you can have one more chance - the answer starts with 'm':");
                    answer2 = scanS.nextLine();

                    if (answer2.equalsIgnoreCase("morado")) {
                        System.out.println("\nYou answered correctly, " + name + "! Great Job!");
                    } 
                    else {
                        System.out.println("\nSorry, " + name + ". The correct answer is 'morado'. Keep practicing your Spanish!");
                    }
                }
                break;

            default: //Code if none of the 5 options are selected  
                System.out.println("\nThat was not one of the options.");
        }

    }
}