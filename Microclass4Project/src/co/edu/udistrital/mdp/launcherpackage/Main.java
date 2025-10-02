/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.mdp.launcherpackage;

import co.edu.udistrital.mdp.letterpackage.LetterFactory;
import co.edu.udistrital.mdp.letterpackage.Letter;

/**
 * Main class to demonstrate the use of the LetterFactory pattern.
 * This program prints each letter of the word "banana" 
 * using the LetterFactory class to create the corresponding Letter objects.
 */
public class Main {
    /**
     * The entry point of the program.
     * This method initializes the word "banana" and iterates through each character,
     * creating a Letter object for each character and printing it.
     * 
     * @param args Command-line arguments (not used in this example).
     */
    public static void main(String[] args) {
        // The word to be processed
        String word = "banana";

        // Loop through each character in the word
        for (int i = 0; i < word.length(); i++) {
            // Get the Letter object for the current character
            Letter l = LetterFactory.get(word.charAt(i));

            // Print the letter with its corresponding position in the word
            l.print(i);
        }
    }
}
