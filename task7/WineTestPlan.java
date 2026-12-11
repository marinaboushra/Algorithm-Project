/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task7;

import java.util.List;
import java.util.Map;

/**
 *
 * @author Salma Hesham
 */

/**
 * Represents the result of planning a single-round wine-tasting test:
 * whether a solution exists with the given number of testers, the tasting
 * schedule mapping each tester ID to the barrels they drink from, and a
 * decoder to identify the poisoned barrel from the testers who die.
 */
public class WineTestPlan {
    // True if the given number of testers can uniquely identify any barrel
    private boolean possible;
    // Number of testers available for the experiment
    private int testers;
    // Maps each tester ID (0 to testers - 1) -> list of barrel indices (0 to 999)
    private Map<Integer, List<Integer>> schedule;

    /**
     * Constructs a new WineTestPlan with feasibility, tester count, and schedule.
     */
    public WineTestPlan(boolean possible, int testers, Map<Integer, List<Integer>> schedule) {
        this.possible = possible;
        this.testers = testers;
        this.schedule = schedule;
    }

    /**
     * Returns whether the poisoned barrel can be uniquely identified in time.
     */
    public boolean isPossible() {
        return possible;
    }

    /**
     * Returns the number of testers used in this plan.
     */
    public int getTesters() {
        return testers;
    }

    /**
     * Returns the mapping from each tester ID to the barrels assigned to them.
     */
    public Map<Integer, List<Integer>> getSchedule() {
        return schedule;
    }

    /**
     * Decodes which barrel is poisoned from the list of testers who die after 30 days.
     * Each dead tester corresponds to a set bit (1) in the barrel's binary ID.
     *
     * @param deadTesters list of tester IDs that died
     * @return the poisoned barrel index (0 to TOTAL_BARRELS - 1), or -1 if invalid/impossible
     */
    public int decode(List<Integer> deadTesters) {
        // Cannot decode if the plan wasn't feasible or no testers died
        if (!possible || deadTesters == null) {
            return -1;
        }

        int poisonedBarrel = 0;
        for (int testerId : deadTesters) {
            // Guard against out-of-range tester IDs
            if (testerId >= 0 && testerId < testers) {
                // Set bit `testerId` to 1 using bitwise OR and left shift
                poisonedBarrel |= (1 << testerId);
            }
        }
        return poisonedBarrel;
    }
    
}
