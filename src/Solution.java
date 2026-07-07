class Solution {

    public static void main(String[] args){
        int[] arr = new int[]{10, 22, 5, 80};
        System.out.println(maxProfit(arr,2));
    }
    static int maxProfit(int prices[], int k) {

        // return fun2(prices, prices.length-1, prices.length-1, 2*k);

        int n = prices.length;
        return fun(prices, n, 2*k);
    }

    static int fun(int[] arr, int cur, int k) {

        if(cur<0) return 0;
        if(k==0) return 0;

        if(k%2==0) { //  sell opportunity
            return  Math.max(arr[cur-1] + fun(arr, cur-1, k-1), fun(arr, cur-1, k));
        }

        // buy opportunity
        return Math.max(fun(arr,cur-1,k-1)-arr[cur-1] ,fun(arr, cur-1, k));


    }
}