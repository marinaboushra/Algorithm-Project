/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package task7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Salma Hesham
 */
public class Task7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        WineTestPlanner planner = new WineTestPlanner();

        // Build the 10-tester plan once for Cases 1–3 (2^10 = 1024 >= 1000 -> possible)
        WineTestPlan plan10 = planner.designWineTests(10);

        // Test Case 1: Lower boundary — 10 testers, barrel 0 (binary 0000000000 -> deadTesters [])
        int poisonedBarrel1 = 0;
        List<Integer> deadTesters1 = getDeadTestersForBarrel(plan10, poisonedBarrel1);
        System.out.println("Test Case 1 (10 testers, barrel " + poisonedBarrel1 + "):"
                + " possible=" + plan10.isPossible()
                + ", deadTesters=" + deadTesters1
                + ", decoded=" + plan10.decode(deadTesters1));

        // Test Case 2: Interior value — 10 testers, barrel 737 (binary 1011100001 -> bits 0, 5, 6, 7, 9)
        int poisonedBarrel2 = 737;
        List<Integer> deadTesters2 = getDeadTestersForBarrel(plan10, poisonedBarrel2);
        System.out.println("Test Case 2 (10 testers, barrel " + poisonedBarrel2 + "):"
                + " possible=" + plan10.isPossible()
                + ", deadTesters=" + deadTesters2
                + ", decoded=" + plan10.decode(deadTesters2));

        // Test Case 3: Upper boundary — 10 testers, barrel 999 (binary 1111100111 -> bits 0, 1, 2, 5, 6, 7, 8, 9)
        int poisonedBarrel3 = 999;
        List<Integer> deadTesters3 = getDeadTestersForBarrel(plan10, poisonedBarrel3);
        System.out.println("Test Case 3 (10 testers, barrel " + poisonedBarrel3 + "):"
                + " possible=" + plan10.isPossible()
                + ", deadTesters=" + deadTesters3
                + ", decoded=" + plan10.decode(deadTesters3));

        // Test Case 4: Just below threshold — 9 testers (2^9 = 512 < 1000 -> impossible)
        WineTestPlan plan9 = planner.designWineTests(9);
        System.out.println("Test Case 4 (9 testers): possible=" + plan9.isPossible()
                + ", scheduleSize=" + plan9.getSchedule().size()
                + ", decoded=" + plan9.decode(List.of(0)));

        // Test Case 5: Problem prompt check — 8 testers (2^8 = 256 < 1000 -> impossible)
        WineTestPlan plan8 = planner.designWineTests(8);
        System.out.println("Test Case 5 (8 testers): possible=" + plan8.isPossible()
                + ", scheduleSize=" + plan8.getSchedule().size()
                + ", decoded=" + plan8.decode(List.of(0, 2, 5)));
    }

    // Helper that simulates which testers die if `poisonedBarrel` is the poisoned one
    private static List<Integer> getDeadTestersForBarrel(WineTestPlan plan, int poisonedBarrel) {
        List<Integer> dead = new ArrayList<>();
        for (Map.Entry<Integer, List<Integer>> entry : plan.getSchedule().entrySet()) {
            if (entry.getValue().contains(poisonedBarrel)) {
                dead.add(entry.getKey());
            }
        }
        Collections.sort(dead);
        return dead;
    }
    
}
