//  MINIMUM PLATFORMS REQUIRED FOR RAILWAY STATION
 import java.util.Arrays;
 class Solution{
    static int minPlatform(int arr[], int dep[])
    {
        int n= arr.length;
        Arrays.sort(arr);
        Arrays.sort(dep);
        int platforms = 1;
        int maxPlatforms = 1;
        int i = 1, j = 0;
 
        while (i < n && j < n) {
            if (arr[i] <= dep[j]) {
                platforms++;
                i++;
            }
            else {
                platforms--;
                j++;
            }
 
            maxPlatforms = Math.max(maxPlatforms, platforms);
        }
 
        return maxPlatforms;
    }
 }
