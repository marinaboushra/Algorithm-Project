/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Collections;

/**
 *
 * @author Salma Hesham
 */
/**
 * Designs a single-round wine-testing schedule using a Divide and Conquer
 * (binary halving) strategy over 1,000 barrels.
 */
public class WineTestPlanner {
    // Total number of wine barrels (indexed 0 through 999)
    private static final int TOTAL_BARRELS = 1000;

    /**
     * Checks whether `testers` is enough to distinguish all 1,000 barrels in one round
     * (2^testers >= 1000) and builds the schedule if possible.
     */
    public WineTestPlan designWineTests(int testers) {
        // Bitwise left shift (1L << testers) computes 2^testers safely without float rounding
        if (testers >= 0 && (1L << testers) >= TOTAL_BARRELS) {
            return new WineTestPlan(true, testers, buildSchedule(testers));
        } else {
            // Not enough testers for a single 30-day round before the 35-day feast
            return new WineTestPlan(false, testers, Collections.emptyMap());
        }
    }

    /**
     * Builds the schedule by viewing each barrel's index as a binary number.
     * Each tester `bit` handles one binary place value (halving the search space),
     * tasting every barrel whose `bit`-th bit equals 1.
     */
    private Map<Integer, List<Integer>> buildSchedule(int testers) {
        Map<Integer, List<Integer>> schedule = new HashMap<>();

        // Initialize an empty barrel list for every tester
        for (int b = 0; b < testers; b++) {
            schedule.put(b, new ArrayList<>());
        }

        // Assign each barrel to testers based on the 1-bits in the barrel's index
        for (int barrel = 0; barrel < TOTAL_BARRELS; barrel++) {
            for (int bit = 0; bit < testers; bit++) {
                // Shift `barrel` right by `bit` positions and mask with 1 to read that bit
                if (((barrel >> bit) & 1) == 1) {
                    schedule.get(bit).add(barrel);
                }
            }
        }

        return schedule;
    }
}