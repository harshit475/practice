public class Gfg5 {

    public static void main(String[] args) {

            //mmt
            // Online IDE - Code Editor, Compiler, Interpreter

            System.out.println("Welcome to Online IDE!! Happy Coding :)");

            //         Given a sorted 2D matrix mat[][] of size n x m that was initially filled such that:
            // The elements increase left to right across rows.
            // The first element of each row is greater than the last element of the previous row.
            // This gives a structure similar to a flattened 1D sorted array.
            // This matrix was logically rotated (like a 1D rotated sorted array). That means, if you flattened the matrix into a single sorted 1D array and rotated it at some pivot,
            // then placed the values back row by row, you'd get the current mat.
            // Determine whether a given target value x exists in the matrix.


            // Examples:
            // Input: mat [][]= [[7, 8, 9, 10], x = 3
            //                  [11, 12, 13, 1],
            //                  [2, 3, 4, 5]]
            // Output: true
            // Explanation: 3 is located at the 3rd row and 2nd column.
            // Input: mat[][] = [[6, 7, 8], x = 10
            //                  [9, 1, 2],
            //                  [3, 4, 5]]
            // Output: false
            // Explanation: The value 10 does not exist in the matrix.
            int[][] mat = {
                    {7, 8, 9, 10},
                    {11, 12, 13, 1},
                    {2, 3, 4, 5}
            };
            int x = 3;
            int n = mat.length;
            int m = mat[0].length;
            int l = 0, r = n*m-1;
            int mid;
            int row ,col ;

            while(l<=r){
                mid = (r+l)/2;
                row = mid/m;
                col = mid%m;
                if(mat[row][col]==x){
                    System.out.println("True");
                    break;
                }
                else if(fun(mat,n,m,l)<=fun(mat,n,m,mid)){ // left is sorted

                    if(fun(mat,n,m,l)<=x  && x<fun(mat,n,m,mid)){
                        r = mid-1;
                    }
                    else{
                        l = mid+1;
                    }
                }
                else{
                    if(fun(mat,n,m,mid)<x  && x<=fun(mat,n,m,r)){
                        l = mid+1;
                    }
                    else{
                        r = mid-1;
                    }
                }
            }
            System.out.println("False");
        }

        static int fun(int[][] arr , int n, int m, int mid){
            return arr[mid/m][mid%m];
        }

}
