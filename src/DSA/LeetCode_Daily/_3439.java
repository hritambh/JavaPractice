package DSA.LeetCode_Daily;


/*You are given an integer eventTime denoting the duration of an event, where the event occurs from time t = 0 to time t = eventTime.
You are also given two integer arrays startTime and endTime, each of length n. These represent the start and end time of n non-overlapping meetings, where the ith meeting occurs during the time [startTime[i], endTime[i]].
You can reschedule at most k meetings by moving their start time while maintaining the same duration, to maximize the longest continuous period of free time during the event.
The relative order of all the meetings should stay the same and they should remain non-overlapping.
Return the maximum amount of free time possible after rearranging the meetings.
Note that the meetings can not be rescheduled to a time outside the event.
Example 1:
Input: eventTime = 5, k = 1, startTime = [1,3], endTime = [2,5]
Output: 2
Explanation:*/

public class _3439 {
    public static void main(String[] args) {
        int eventTime = 5;
        int k = 2;
//        int[] startTime = {0,1,2,3,4};
//        int[] endTime = {1, 2, 3, 4, 5};


        eventTime = 10;
        k = 1;
        int[] startTime = {0,2,9};
        int[] endTime ={1,4,10};

//                System.out.println("njdssdk");
        System.out.println(maxFreeTime(eventTime,k,startTime,endTime));
    }

        public static int maxFreeTime(int eventTime, int k, int[] startTime, int[] endTime) {
            int count = startTime.length;
            System.out.println("Count is "+ count);
            int max = 0;
            int[] prefixSum = new int[count + 1];

            System.out.print("Prefic sum is =>  ");
            for (int i = 0; i < count; i++) {
                prefixSum[i + 1] = prefixSum[i] + endTime[i] - startTime[i];
                System.out.print(prefixSum[i+1]+ " ");
            }
            System.out.println();

            for (int i = k - 1; i < count; i++) {
                System.out.print("i = "+ i );
                int occupied = prefixSum[i + 1] - prefixSum[i - k + 1];
                System.out.print("  ||  occupied = "+ occupied );
                int windowEnd = (i == count - 1) ? eventTime : startTime[i + 1];
                System.out.print(" windowEnd = "+ windowEnd );
                int windowStart = (i == k - 1) ? 0 : endTime[i - k];
                System.out.print(" windowStart = "+ windowStart );
                max = Math.max(max, windowEnd - windowStart - occupied);
                System.out.println();
            }

            return max;
        }
}
