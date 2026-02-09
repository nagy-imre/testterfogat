/*
* File: Solution.java
* Author: Nagy Imre
* Copyright: 2026, Nagy Imre
* Group: Szoft II/E
* Date: 2026-02-09
* Github: https://github.com/nagy-imre/
* Licenc: MIT
*/

package com.example;

import java.util.Scanner;

public class Solution {
    public void startTask01() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Testátló: ");
        String diagonalString = sc.nextLine();
        double diagonal = Double.parseDouble(diagonalString);
        double volume = calcVolume(diagonal);
        // System.out.println("Térfogat: " + volume);
        System.out.printf("Térfogat: %10.2f\n", volume);
        sc.close();
    }

    public double calcVolume(double diagonal) {
        return Math.pow(diagonal, 3) / Math.sqrt(27);
    }
}
