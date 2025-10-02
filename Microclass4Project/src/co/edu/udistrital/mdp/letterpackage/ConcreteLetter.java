/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.mdp.letterpackage;

/**
 * Concrete implementation of the Letter interface.
 * This class represents an individual letter and its intrinsic property (the character itself).
 */
public class ConcreteLetter implements Letter {
    
    // Intrinsic property: The actual character that the letter represents.
    private final char value; 
    
    /**
     * Constructor to initialize the ConcreteLetter with a specific character.
     * 
     * @param v The character to be associated with this letter.
     */
    ConcreteLetter(char v) { 
        this.value = v; 
    }

    /**
     * Prints the letter and its position in the word.
     * 
     * @param position The position of this letter in a given word or string.
     */
    public void print(int position) {
        System.out.println("Letra " + value + " en posición " + position);
    }
}
