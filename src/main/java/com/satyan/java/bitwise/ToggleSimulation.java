package com.satyan.java.bitwise;

import lombok.Getter;

import java.util.Scanner;

/**
 * <p>
 * Taking the example of toggle buttons on a phone screen, each button has either on or off state, essentially requiring only 1 bit to store the state.
 * Memory operations on hardware always work on the whole byte, considered as the smallest unit of memory for storage operations. So, many programming languages use the byte as the smallest data structure.
 * For storing a boolean, 7 bits out of 8 are wasted and in scaled applications with multiple toggle screens, the memory wasted can be significant.
 * This class defines the methods set(), clear(), flip() and read() which use bitwise operators to make use of bit-level memory to store the toggle states instead of 1 byte per switch.
 * </p>
 *
 * Storing multiple values into a single byte is called bit-packing.
 * @see <a href="https://youtu.be/z7wVUfnm7M0?si=6toKcRirStpXaewO">Bitwise operations</a>
 *
 */
@Getter
public class ToggleSimulation {
    private static final byte MOST_SIGNIFICANT_BIT_POS = 7; //bits in a byte indexed from 0 to 7, right to left.
    private byte word;

    public ToggleSimulation (byte buttonStates) {
        word = buttonStates;
        //Scanner scan = new Scanner(System.in);
        //byte bar = scan.nextByte();
        //scan.close();
        String binRep = String.format("%8s", Integer.toBinaryString(word & 0xFF)).replace(' ', '0');
        System.out.println(binRep);
    }

    public void switchOn(byte shiftPos) {
        word = set(shiftPos);
        String binRep = String.format("%8s", Integer.toBinaryString(word & 0xFF)).replace(' ', '0');
        System.out.println(binRep);
    }

    public void switchOff(byte shiftPos) {
        word = clear(shiftPos);
        String binRep = String.format("%8s", Integer.toBinaryString(word & 0xFF)).replace(' ', '0');
        System.out.println(binRep);
    }

    public void toggle(byte shiftPos) {
        word = flip(shiftPos);
        String binRep = String.format("%8s", Integer.toBinaryString(word & 0xFF)).replace(' ', '0');
        System.out.println(binRep);
    }

    public void getState(byte shiftPos) {
        System.out.println(read(shiftPos));
    }

    /**
     * Set the bit at a specific position in the word to 1.
     * @param shiftPos the position to set the bit to 1 (indexed from 0).
     * @return the word with the bit at shiftPos set to 1.
     */
    private byte set(byte shiftPos) {
        if (shiftPos > MOST_SIGNIFICANT_BIT_POS) {
            throw new IllegalArgumentException("shiftPos out of bounds");
        }
        return (byte) (word | (1 << shiftPos)); // 1 here is used to create an operand using which the desired result can be evaluated. This operand is called a mask.
    }

    /**
     * Set the bit at a specific position in the word to 0.
     * @param shiftPos the position to set the bit to 0 (indexed from 0).
     * @return the word with the bit at shiftPos set to 0.
     */
    private byte clear(byte shiftPos) {
        if (shiftPos > MOST_SIGNIFICANT_BIT_POS) {
            throw new IllegalArgumentException("shiftPos out of bounds");
        }
        return (byte) (word & ~(1 << shiftPos));
    }

    /**
     * Flip the bit at a specific position in the word.
     * @param shiftPos the position to flip the bit (indexed from 0).
     * @return the word with the bit at shiftPos flipped.
     */
    private byte flip(byte shiftPos) {
        if (shiftPos > MOST_SIGNIFICANT_BIT_POS) {
            throw new IllegalArgumentException("shiftPos out of bounds");
        }
        return (byte) (word ^ (1 << shiftPos));
    }

    /**
     * Read the bit at a specific position in the word.
     * @param shiftPos the position of the bit to read (indexed from 0).
     * @return the byte sized bit (0 or 1) at shiftPos.
     */
    private byte read(byte shiftPos) {
        if (shiftPos > MOST_SIGNIFICANT_BIT_POS) {
            throw new IllegalArgumentException("shiftPos out of bounds");
        }
        return (byte) ((word >> shiftPos) & 1);
    }
}
