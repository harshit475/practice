public class Gfg4 {

    public static void main(String[] args) {


//        Imagine you are running the pricing system for OYO.
//                Every night/or Week, thousands of hotels room prices is calculated depending on the contract.
//
//        Hotels don’t like flat pricing — they want prices that adapt based on demand:
//	•	If a hotel is almost full (say more than 80% of rooms are booked), guests should pay more — maybe 10% higher.
//	•	If a hotel is nearly empty (less than 30% filled), the hotel would rather lower the price — maybe 5% less — to attract bookings.
//	•	Each hotel can set its own rules. Some might increase by 20%, others by 15%, some don’t care at all.
//
//        Your task:
//        1.	Design a component that can take all the booking activity for a hotel over a given time period and compute the amounts.
//        2.	If the contract is daily, the split should be calculated for each day separately.
//        3.	If the contract is weekly, the split should be grouped by week.
//
//
//
//        RoomPriceCalculcationStartegy ->
//                - calculateRoomPrice()
//
//
//        AlmostFullStrategy
//                - calculateRoomPrice()
//                - return 1.1;
//
//        Entities -
//
//        class Hotel {
//            private String hotelName;
//            private String hotelLocation;
//            private int numberOfRooms;
//            private int pricePerRoom;
//            private int occupancy;
//            private String splitType;
//        }
//
//        class RoomPriceManager{
//
//            private Hotel hotel;
//            private RoomPriceCalculationStategy priceStrategy;
//            private int delta;
//
//            RoomPriceManager(Hotel hotel, int delta){
//                this.hotel  = hotel;
//                if(hotel.occupancy>80){
//                    priceStrategy = new AlmostFullStrategy(delta);
//                }
//                else{
//                    priceStrategy = new AlmostEmptyStrategy(delta);
//                }
//
//            }
//
//            calculatePriceForRoom(){
//
//                int mult = priceStrategy.getRoomMultipleir();
//                int price = hotel.getpricePerRoom();
//
//                if(splitType.equals("Daily)){
//                return price*mult;
//            }
//      else{		// weekly
//                return price*mult*7;
//            }
//        }
//
//    }
//
//    class Main{
//        public static void main(String[] args){
//            Hotel hotel = new Hotel("JK", "Delhi",4,5000,50,"Daily");
//
//            RoomPriceManager priceManager = new PriceManager(hotel, 15);
//
//            System.out.println(priceManager.calculatePriceForRoom());
//        }
//    }
//    interface RoomPriceCalculationStategy{
//
//        int getRoomPriceMultiplier(int val)
//    }
//
//    class AlmostFullHotel implements RoomPriceCalculationStrategy{
//
//        int val;
//
//        AlmostFullHotel(int val){ this.val = val;}
//
//        @override
//        int getRoomPriceMultiplier(){
//            return 1+ this.val/100;
//        }
//    }



//
//
//        Given an array of integers heights representing the histogram's bar height where the width of each bar is 1, return the area of the largest rectangle in the histogram.
//
//
//
//        Example 1:
//
//        Input: heights = [2,1,5,6,2,3]
//        Output: 10
//        Explanation: The above is a histogram where width of each bar is 1.
//        The largest rectangle is shown in the red area, which has an area = 10 units.
//
//                Example 2:
//
//        Input: heights = [2,4]
//        Output: 4
//
//        Constraints:
//
//        1 <= heights.length <= 105
//        0 <= heights[i] <= 104
//
//        0,1,2,3,4,5 // index
//        2,1,5,6,2,3
//        2,1,1,5,1,2
//        1,1,2,2,2,3
//
//        2,6,
//                https://leetcode.com/problems/largest-rectangle-in-histogram/description/
//        class Solution {
//            public int largestRectangleArea(int[] heights) {
//                int n = heights.length;
//                int[] ps = prevSmaller(heights, n);  // index of ps element
//                int[] ns = nextSmaller(heights, n);  // // index of ns element
//
//                int ans = 0;
//                for(int i=0;i<n;i++){
//                    ans = Math.max(ans, heights[i]*(ns[i]-ps[i]));
//                }
//
//                return ans;
//            }
//
//            int[] prevSmaller(int[] heights, int n){
//                int[] ps = new int[n];
//                Stack<Integer> st = new Stack<>();
//
//                // 2,1,5,6,2,3
//                // 1,2,
//                // -1,-1,0,2,1
//                for(int i=0;i<n;i++){
//                    while(!st.isEmpty() && arr[i]<arr[st.peek()]){
//                        s.pop();
//                    }
//
//                    int temp = !s.isEmpty() ? st.peek() : -1;
//                    ps[i] = temp;
//                    st.push(arr[i]);
//                }
//            }
//
//            int[] nextSmaller(int[] heights, int n){
//                int[] ns = new int[n];
//                Stack<Integer> st = new Stack<>();
//
//                for(int i=n-1;i>-1;i--){
//
//                    while(!st.isEmpty() && arr[i]>arr[st.peek()]){
//                        s.pop();
//                    }
//
//
//                    int temp = !s.isEmpty() ? st.peek() : n;
//                    ns[i] = temp;
//                    st.push(arr[i]);
//                }
//            }
//        }
//
//
//
//
//
//
//
//import java.util.ArrayList;
//import java.util.List;
//
//        public class UserManager {
//            private List<String> users = new ArrayList<>();
//
//            public void addUser(String user) {
//                if (!users.contains(user)) {
//                    users.add(user);
//                }
//            }
//
//            public List<String> getUsers() {
//                return users;
//            }
//
//            public void removeUser(String user) {
//                if (users.contains(user)) {
//                    users.remove(user);
//                }
//            }
//
//            public static void main(String[] args) {
//                UserManager manager = new UserManager();
//                manager.addUser("Alice");
//                manager.addUser("Bob");
//                manager.removeUser("Alice");
//                System.out.println(manager.getUsers());
//            }
//        }
    }
}
