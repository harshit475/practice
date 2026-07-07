//import java.util.ArrayList;
//import java.util.List;
//
//public class Try6 {
//
////    public static void main(String[] args) {
//      Mobikwik
////        Given a string s, partition s such that every substring of the partition is a palindrome.
////        Return all possible palindrome partitioning of s.
////
////                Example 1:
////        Input: s = "aab"
////        Output: [["a","a","b"],["aa","b"]]
////        Example 2:
////        Input: s = "a"
////        Output: [["a"]]
////
////        Constraints:
////        1 <= s.length <= 16
////        s contains only lowercase English letters.
//
//        // aabbaacde
//        // aabbaa c d e
//        // aa bb aa c d e
//
////        String s = "aab";
////        int n = s.length();
////        List<List<String>> res = new ArrayList<>();
////
////        dfs(0, s, new ArrayList<>(), res);
////
////        System.out.println(res);
////
////    }
////
////    static void dfs(int start, String s, List<String> cur, List<List<String>> res){
////        if(start==s.length()){
////            res.add(new ArrayList<>(cur));
////            return;
////        }
////
////        for(int i = start; i<s.length();i++){
////            if(isPalindrome(s,start,i)){
////                cur.add(s.substring(start,i+1));
////                dfs(i+1, s, cur, res);
////                cur.remove(cur.size()-1);
////            }
////        }
////    }
////
////    static boolean isPalindrome(String s, int l, int r){
////        while(l<r){
////            if(s.charAt(l)!=s.charAt(r)){
////                return false;
////            }
////            l++;
////            r--;
////        }
////        return true;
////    }
//
//
//
//
//
////    You are given an m x n matrix board containing letters 'X' and 'O', capture regions that are surrounded:
////    Connect: A cell is connected to adjacent cells horizontally or vertically.
////    Region: To form a region connect every 'O' cell.
////            Surround: A region is surrounded if none of the 'O' cells in that region are on the edge of the board.
////            Such regions are completely enclosed by 'X' cells.
////    To capture a surrounded region, replace all 'O's with 'X's in-place within the original board. You do not need to return anything.
////
////            Example 1:
////    Input: board =
////    [
////    ["X","X","X","X"],
////    ["X","O","O","X"],
////    ["X","X","O","X"],
////    ["X","O","X","X"]]
////    Output:
////    [["X","X","X","X"],
////    ["X","X","X","X"],
////    ["X","X","X","X"],
////    ["X","O","X","X"]]
////    Explanation:
////    In the above diagram, the bottom region is not captured because it is on the edge of the board and cannot be surrounded.
////    Example 2:
////    Input: board = [["X"]]
////    Output: [["X"]]
////
////    Constraints:
////    m == board.length
////    n == board[i].length
////1 <= m, n <= 200
////    board[i][j] is 'X' or 'O'.
//
//    public static void main(String[] args) {
//        int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
//
//        int m =arr.length;
//        int n = arr[0].length;
//
//        //column
//        for(int i=0;i<m;i++){
//            if(arr[i][0])=='0') dfs(arr, i,0);
//            if(arr[i][n-1]=='0') dfs(arr,i,n-1);
//        }
//
//        for(int j=0;j<n;j++){
//            if(arr) dfs(arr,0,j);
//            dfs(arr,m-1,j);
//        }
//
//        //replace X
//        for(int i=0;i<m;i++){
//            for(int j=)
//        }
//
//
//    }
//
//    void dfs(int[][] arr, int r, int c){
//        int m = arr.length;
//        int n = arr[0].length;
//
//        if(r<0 || c<0 || r>=m || c>=n || arr[r][c]!='0'){
//            return;
//        }
//
//        arr[r][c] = '1';
//
//        dfs(arr,r+1,c);
//        dfs(arr,r-1,c);
//        dfs(arr,r,c+1);
//        dfs(arr,r,c-1);
//
//    }
//}
