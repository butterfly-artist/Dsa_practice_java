import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        int N=100001;
        int dp[] =new int[N+1];
        for(int i=0;i<=4;i++){
            dp[i]=1;
        }
        int mod=1000000007;
        for(int i=5;i<=N;i++){
            dp[i]=(dp[i-1]+dp[i-5])%mod;

        }
        while(T-->0){
            int n=sc.nextInt();
            System.out.println(dp[n]);
        }
        
    }
}
// h
// You are given a floor of size 5xN. You ave tiles of 2 different sizes: 5 x 1 and 1 x 5. You have to do the flooring using these tiles in the following way:Floor space should be completely covered by tiles.You cannot break tiles, i.e, you have to use a tile entirely or not at all.Any tile should not extend beyond the floor space.Tiles should be placed parallel to the floor boundaries.Your task is to find the number of ways in which you can lay the tiles on the floor.

// Input Format
// The first line of input contains T - number of test cases. It is followed by T lines, each line contains N - the length of the floor. The width of the floor is fixed to be 5.

// Output Format
// For each test case, print the number of ways in which you can lay the tiles on the floor, separated by new line. Since the output can be very large, print result % 1000000007 [1e9+7].

// Constraints
// 30 points
// 1 <= T <= 100
// 1 <= N <= 20

// 70 points
// 1 <= T <= 105
// 1 <= N <= 105

// Example
// Input
// 2
// 3
// 7

// Output
// 1
// 4

// Explanation

// Test Case 1:
// The only way possible is to place 3 tiles vertically.

// Test Case 2:
// We can tile the floor in the following ways:Place 7 tiles verticallyPlace 1 tile vertically, 5 tiles horizontally and 1 tile verticallyPlace 5 tiles horizontally and 2 tiles verticallyPlace 2 tiles vertically and 5 tiles horizontally
