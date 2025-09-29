package com.mycompany.cricketmatch;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

// ==============================
// Question 1: SA Cricketer Application
// Using single and two-dimensional arrays
// ==============================

import java.util.Scanner;

public class Cricketmatch {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1️⃣ Declare batsmen names
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB De Villiers"};

        // 2️⃣ Declare stadium names
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};

        // 3️⃣ Create 2D array to store runs scored [stadium][batsman]
        int[][] runs = new int[3][3];

        System.out.println("=== SA CRICKETER APPLICATION ===");

        // 4️⃣ Get runs scored input for each batsman at each stadium
        for (int i = 0; i < stadiums.length; i++) {
            for (int j = 0; j < batsmen.length; j++) {
                System.out.print("Enter the number of runs scored by "
                                 + batsmen[j] + " at " + stadiums[i] + ": ");
                runs[i][j] = input.nextInt();
            }
        }

        System.out.println("\nRUNS SCORED REPORT");
        System.out.println("-------------------");

        // 5️⃣ Display runs scored by each batsman at each stadium
        for (int i = 0; i < batsmen.length; i++) {
            for (int j = 0; j < stadiums.length; j++) {
                System.out.println(batsmen[i] + " runs scored at " + stadiums[j] + ": " + runs[j][i]);
            }
            System.out.println();
        }

        //6️⃣ Calculate total runs per stadium
        int[] totalStadiumRuns = new int[stadiums.length];
        for (int i = 0; i < stadiums.length; i++) {
            int total = 0;
            for (int j = 0; j < batsmen.length; j++) {
                total += runs[i][j];
            }
            totalStadiumRuns[i] = total;
        }

        // 7️⃣ Display total runs per stadium
        System.out.println("TOTAL RUNS AT STADIUMS");
        System.out.println("------------------------");
        for (int i = 0; i < stadiums.length; i++) {
            System.out.println(stadiums[i] + ": " + totalStadiumRuns[i]);
        }

        // 8️⃣ Find and display stadium with the most runs
        int maxRuns = totalStadiumRuns[0];
        String topStadium = stadiums[0];
        for (int i = 1; i < stadiums.length; i++) {
            if (totalStadiumRuns[i] > maxRuns) {
                maxRuns = totalStadiumRuns[i];
                topStadium = stadiums[i];
            }
        }
        System.out.println("\nSTADIUM WITH THE MOST RUNS: " + topStadium);

        // 9️⃣ Calculate total runs per batsman
        System.out.println("\nTOTAL RUNS PER BATSMAN");
        System.out.println("------------------------");
        for (int j = 0; j < batsmen.length; j++) {
            int total = 0;
            for (int i = 0; i < stadiums.length; i++) {
                total += runs[i][j];
            }
            System.out.println(batsmen[j] + ": " + total);
        }

        input.close();
    }
}

