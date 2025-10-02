/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.mdp.letterpackage;

/**
 * Letter interface defines the contract for letter objects.
 * Any class implementing this interface must provide an implementation
 * of the print method, which prints the letter's information given its position.
 */
public interface Letter {
    
    /**
     * Prints the letter along with its position.
     * 
     * @param position The position of the letter in a word or string.
     */
    void print(int position);
}
