import java.util.ArrayList;
import java.util.Arrays;

public class Gfg {

    public static void main(String[] args) {

        //cvent r1

        // immutable classes
        // singelton classes
        // factory dp
        //
//        Given an integer array nums, return the length of the longest strictly increasing subsequence.
//                A subsequence is a sequence that can be derived from an array by deleting some or no elements
//                without changing the order of the remaining elements. For example, [3,6,2,7] is a subsequence of the array [0,3,1,6,2,2,7].
//
//
//        Example 1:
//        Input: nums = [10,9,2,5,3,7,101,18]
//        Output: 4
//        Explanation: The longest increasing subsequence is [2,3,7,101], therefore the length is 4.
//        Example 2:
//        Input: nums = [0,1,0,3,2,3]
//        Output: 4
//        Example 3:
//        Input: nums = [7,7,7,7,7,7,7]
//        Output: 1


        int[] arr = new int[]{10,9,2,5,3,7,101,18};
        int n = arr.length;
        //dp[i] - lis till for i elements
        int[] dp = new int[n+1];
        Arrays.fill(dp,1);
        int ans = 0;
        for(int i=1;i<=n;i++){
            for(int j=1;j<i;j++){
                if(arr[i-1]>arr[j-1]){
                    dp[i] = Math.max(dp[i],dp[j]+1);
                }
            }
            ans = Math.max(ans,dp[i]);
        }

        System.out.println(ans);



//        Given an array A of positive integers. Your task is to find the leaders in the array.
//         An element of array is leader if it is greater than or equal to all the elements to its
//        right side. The rightmost element is always a leader. 
//
//
//        Example 1:
//        Input:
//        n = 6
//        A[] = {16,17,4,3,5,2}

//        Output: 17 5 2
//        Explanation: The first leader is 17
//        as it is greater than all the elements
//        to its right.  Similarly, the next
//        leader is 5. The right most element
//        is always a leader so it is also
//        included.
//
//
//                Example 2:
//        Input: n = 5 A[] = {1,2,3,4,0} Output: 4 0
//                                {4,4,4,4,0}



    }

    static int fun(int[] arr, int n){
        if(n<0) return 0;

        int cur = arr[n-1];
        int ans = 0;
        for(int i=n-1; i>-1;i--){

            if(arr[i]<cur){
                ans = Math.max(ans, 1+fun(arr,i));
            }

        }


        return ans;

    }


    // cvent - r2

    // /*
    // * Click `Run` to execute the snippet below!
    // */
    //
    //import java.io.*;
    //import java.util.*;
    //
    ///*
    // * To execute Java, please define "static void main" on a class
    // * named Solution.
    // *
    // * If you need more classes, simply define them inline.
    // */
    //
    //// Ticket Booking
    //
    //// List of Movies, search
    //// Select , Open Movie
    //// Check seat, book
    //
    //// Movie
    //// movieId
    //// movieName
    //// movieGenre
    //// movieDuration
    //// movie Cast
    //
    //
    //// Get - api/v1/movie/list?movieName=&movieGenre&
    //
    //
    //// Theater
    //// TheaterId
    //// ThearterName
    //// TheaterLocation
    //// ShowInfoList
    //// List<BookedSeatIds>
    //// List<AvailableSeatIds>
    //
    //// List of Theaters - Get - api/v1/theater/list/{movieId}
    //
    //Theater : [
    //  TheaterId:1
    //  ..
    //  ..
    //  showInfoList : [ , , , , ]  //
    //]
    //
    //
    //
    //// Notificaiton -
    //
    //
    //// ShowInfo
    //// movieId
    //// TheaterId
    //// ShowTiming
    //// ShowDate
    //
    //
    //// Seat
    //// SeatId
    //// isBooked
    //
    //// BookedSeatIds - Get - api/v1/seat/list/{theaterId}?isBooked=true
    //// AvailableSeatIds - Get - api/v1/seat/list/{theaterId}?isBooked=false
    //
    //
    //
    //class Solution {
    //  public static void main(String[] args) {
    //    ArrayList<String> strings = new ArrayList<String>();
    //    strings.add("Hello, World!");
    //    strings.add("Welcome to CoderPad.");
    //    strings.add("This pad is running Java " + Runtime.version().feature());
    //
    //    for (String string : strings) {
    //      System.out.println(string);
    //    }
    //  }
    //}

}
