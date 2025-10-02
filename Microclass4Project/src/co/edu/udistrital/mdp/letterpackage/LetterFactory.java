/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udistrital.mdp.letterpackage;

import java.util.HashMap;
import java.util.Map;

/**
 * LetterFactory class implements the Flyweight Factory pattern.
 * It manages a pool (cache) of Letter objects to avoid creating duplicate instances 
 * for the same character.
 */
public class LetterFactory {
    
    // A static Map to store and reuse Letter objects based on their character key
    private static Map<Character, Letter> pool = new HashMap<>();

    /**
     * Returns a Letter object corresponding to the given character.
     * If the Letter object for the character does not exist in the pool,
     * it creates a new ConcreteLetter, adds it to the pool, and returns it.
     * Otherwise, it returns the existing Letter from the pool.
     *
     * @param c The character for which a Letter object is requested.
     * @return The Letter object associated with the character.
     */
    public static Letter get(char c) {
        pool.putIfAbsent(c, new ConcreteLetter(c)); // Add new Letter if absent
        return pool.get(c);                          // Return the Letter from the pool
    }
}
