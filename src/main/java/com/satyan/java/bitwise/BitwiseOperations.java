package com.satyan.java.bitwise;

public class BitwiseOperations {
    /**
     * &, |, ^, <<, >>
     */
    public static void main(String[] args) {
        ToggleSimulation toggleSimulation = new ToggleSimulation((byte) 8);
        toggleSimulation.switchOn((byte) 2);
        toggleSimulation.switchOff((byte) 3);
        toggleSimulation.toggle((byte) 0);
        toggleSimulation.getState((byte) 2);
    }
}
