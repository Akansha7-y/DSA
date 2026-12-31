// GFG: N Meetings in One Room (Java)
// Approach: Greedy – Activity Selection

// The goal is to schedule the maximum number of meetings in a single room, where no two meetings overlap.
// Greedy strategy
// 1. Sort meetings by their ending time.
// 2. Select the meeting that finishes earliest.
// 3. For every next meeting, check whether its starting time is strictly greater than the ending time of the previously selected meeting.
// 4. If yes, select it.

// CODE:

class Solution {
    public int maxMeetings(int start[], int end[], int n) {

        int[][] meetings = new int[n][2];

        for (int i = 0; i < n; i++) {
            meetings[i][0] = start[i];
            meetings[i][1] = end[i];
        }

        // Sort meetings according to ending time
        Arrays.sort(meetings, (a, b) -> a[1] - b[1]);

        int count = 1;
        int lastEnd = meetings[0][1];

        for (int i = 1; i < n; i++) {

            if (meetings[i][0] > lastEnd) {

                count++;
                lastEnd = meetings[i][1];
            }
        }

        return count;
    }
}