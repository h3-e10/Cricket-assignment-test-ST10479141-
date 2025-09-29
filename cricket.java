/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.cricketmatch;

import java.util.Scanner;

/**
 *
 * @author RC_Student_Lab
 */
public interface cricket {
    // ==============================
// Code 2.2: Abstract Class Cricket
// Implements ICricket
// ==============================

abstract class Cricket implements Icricket {
    protected String batsmanName;
    protected String stadiumName;
    protected int runsScored;

    // Constructor to initialize fields
    public Cricket(String batsmanName, String stadiumName, int runsScored) {
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.runsScored = runsScored;
    }

    // Implement getters
    public String getBatsman() {
        return batsmanName;
    }

    public String getStadium() {
        return stadiumName;
    }

    public int getRunsScored() {
        return runsScored;
    }

    // Abstract method for printing report
    public abstract void printReport();
}
// ==============================
// Code 2.3: Subclass and Main Application
// ==============================



// Subclass extending the abstract class
class CricketRunsScored extends Cricket {
    public CricketRunsScored(String batsmanName, String stadiumName, int runsScored) {
        super(batsmanName, stadiumName, runsScored);
    }

    // Print formatted report
    @Override
    public void printReport() {
        System.out.println("\nBATSMAN RUNS SCORED REPORT");
        System.out.println("***************************");
        System.out.println("CRICKET PLAYER: " + batsmanName);
        System.out.println("STADIUM: " + stadiumName);
        System.out.println("TOTAL RUNS SCORED: " + runsScored);
    }
}

// Main class to run the program
public class Question2 {
    public static void main(String[] args) {
        // Prompt for input
        try (Scanner input = new Scanner(System.in)) {
            // Prompt for input
            System.out.print("Enter the cricketer name: ");
            String batsman = input.nextLine();
            
            System.out.print("Enter the stadium: ");
            String stadium = input.nextLine();
            
            System.out.print("Enter the total runs scored by " + batsman + " at " + stadium + ": ");
            int runs = input.nextInt();
            
            // Create object and print report
            CricketRunsScored report = new CricketRunsScored(batsman, stadium, runs);
            report.printReport();
        }
    }
}



}
