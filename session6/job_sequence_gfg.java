// Job Sequencing Problem – GFG (Java) | Greedy Approach

// Problem: Given an array of jobs where each job contains:
// - id: Unique job ID.
// - deadline: Deadline of the job.
// - profit: Profit earned by completing the job before or on its deadline.
// Each job takes 1 unit of time. Find the maximum number of jobs that can be completed and the maximum profit.
// Greedy Approach
// 1. Sort all jobs in descending order of profit.
// 2. Find the maximum deadline.
// 3. Create an array of slots to track occupied time slots.
// 4. For every job, try to schedule it in the latest available slot before or on its deadline.
// 5. If a slot is available:
//    - Mark the slot as occupied.
//    - Increase the job count.
//    - Add its profit.

// CODE:
class Solution {
    public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {

        int n = deadline.length;

        // Store jobs as {deadline, profit}
        int[][] jobs = new int[n][2];

        int maxDeadline = 0;

        for (int i = 0; i < n; i++) {
            jobs[i][0] = deadline[i];
            jobs[i][1] = profit[i];

            maxDeadline = Math.max(maxDeadline, deadline[i]);
        }

        // Sort jobs by profit in descending order
        Arrays.sort(jobs, (a, b) -> b[1] - a[1]);

        // Track available time slots
        boolean[] slots = new boolean[maxDeadline + 1];

        int count = 0;
        int maxProfit = 0;

        for (int i = 0; i < n; i++) {

            int d = jobs[i][0];
            int p = jobs[i][1];

            // Find the latest available slot
            for (int j = d; j >= 1; j--) {

                if (!slots[j]) {

                    slots[j] = true;

                    count++;
                    maxProfit += p;

                    break;
                }
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        ans.add(count);
        ans.add(maxProfit);

        return ans;
    }
}