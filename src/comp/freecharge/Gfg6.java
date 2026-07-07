package comp.freecharge;

public class Gfg6 {
    public static void main(String[] args) {

//        Given an array height[] of non-negative integers where each element represents the height of a bar, compute how much water it can trap after raining.
//        height = [3, 0, 2, 0, 4]
                    //[1,0,1] -> 1
//                [2,0,1,0,2] -> 5 (2+1+2)

//        int[] height = new int[]{3, 0, 2, 0, 4};
//        int n = height.length;
//
//        int[] left = new int[n];
//        left[0] = height[0];
//        for(int i=1;i<n;i++){
//            left[i] = Math.max(left[i-1],height[i]);
//        }
//
//        int[] right = new int[n];
//        right[n-1] = height[n-1];
//        for(int i=n-2;i>-1;i--){
//            right[i] = Math.max(right[i+1],height[i]);
//        }
//
//        int res = 0;
//        for(int i=1;i<n-1;i++){
//
//            res += Math.min(left[i],right[i]) - height[i];
//        }
//
//        System.out.println("Total water = " + res);


//        print od even no, using 2 sperate threads

        int n = 100;
        SharedResource sharedResource = new SharedResource();

        Thread oddThread = new Thread(()->{

            for(int i=0;i<50;i++){
                try {
                    sharedResource.printOdd();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread evenThread = new Thread(()->{

            for(int i=0;i<50;i++){
                try {
                    sharedResource.printEven();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        oddThread.start();
        evenThread.start();


    }



}
