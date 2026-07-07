public class Gfg2 {

    public static void main(String[] args) {

        // airtel r1
        // Executor thread pool
        // Transactional annotation
        // singelton dp


//        Given N non-negative integers A[0], A[1], ..., A[N-1] , where each represents a point at coordinate (i, A[i]).
//        N vertical lines are drawn such that the two endpoints of line i is at (i, A[i]) and (i, 0).
//                Find two lines, which together with x-axis forms a container, such that the container contains the most water.
//                You need to return this maximum area.
//        Note: You may not slant the container. It is guaranteed that the answer will fit in integer limits.

//        Problem Constraints
//
//        1 <= N <= 105
//        1 <= A[i] <= 105
//
//        Input Format
//
//        Single Argument representing a 1-D array A.
//
//        Output Format
//
//        Return single Integer denoting the maximum area you can obtain.
//
//        Example Input
//
//        Input 1:
//        A = [1, 5, 4, 3]
//            0   1  2  3
//
//            0 1  0 0
//
//        Input 2:
//
//        A = [1]
//        Example Output
//        Output 1:
//        6
//        Output 2:
//
//        0
//
//
//        Example Explanation
//
//        Explanation 1:
//        5 and 3 are distance 2 apart. So size of the base = 2. Height of container = min(5, 3) = 3.
//        So total area = 3 * 2 = 6
//
//
//        Explanation 2:
//        No container is formed.


//        A = [1, 5, 4, 3]


//        int[] arr = new int[]{1,5,4,3};
//        int l = 0, r= arr.length-1;
//        int ans = 0, width,height;
//        while(l<r){
//
//            width = r-l;
//            height = Math.min(arr[l],arr[r]);
//
//            ans = Math.max(ans, width*height);
//
//            if(arr[l]<arr[r]) l++;
//            else r--;
//        }
//
//        System.out.println(ans);


        // loop is in linkedin list
//        3 -> 2 -> 4 -> 5 -> 6
//                ^         |
//          |         |
//        - - - - - -
        // 3 -> 2 -> 4 -> 5 -> 6 -> NULL


//        Given a sorted array of integers A of size N and an integer B,
//where array A is rotated at some pivot unknown beforehand.
//
//For example, the array [0, 1, 2, 4, 5, 6, 7] might become [4, 5, 6, 7, 0, 1, 2].
//
//Your task is to search for the target value B in the array. If found, return its index; otherwise, return -1.
//
//You can assume that no duplicates exist in the array.
//
//NOTE: You are expected to solve this problem with a time complexity of O(log(N)).


        int[] arr = new int[]{4,5,6,7,0,1,2};
                        //    0 1 2 3 4 5 6
        int l = 0, r = arr.length-1;
        int mid ;
        int ans =-1;
        int target = 4;
        int n = arr.length;
        while(l<=r){
            mid = (l+r)/2;
            if(arr[mid]==target){
                ans = mid;
                break;
            }
            else if(mid<n-1 && arr[mid]>arr[mid+1]){   // found sorted arr start = mid+1
                if(target<=arr[r]){
                    l = mid+1;
                }
                else if(target>=arr[l]){
                    r= mid-1;
                }
            }
            else if(arr[l]<arr[mid]){

            }

        }

    }
}

// Airtel r2

//1. Static keyword usage, why it restricts to create object.
//2.
//B extends A
//A a = new B();
//B b = new A();
//Payment Service
//CashBack Service (provides cashback based on rules)
//Order Service
//Auth Service
//
//
//CLient -> api gateway -> service discovery (server side) ->  auth service - > jwt token
//CLient -> api gateway -> service discovery (server side) -> Order service -> add items to cart
//
//topic 1
//part-1			cons1
//
//part-2			cons2

