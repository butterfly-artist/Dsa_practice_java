import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int T=sc.nextInt();
        int mod=1000000007;
        int n=1000000;
        long dp[]=new long[n+1];
        dp[0]=1;

        for(int i=1;i<=n;i++){
            dp[i]=(dp[i-1]*i)%mod;
        }

        while(T-->0){
            int N=sc.nextInt();
            System.out.println(dp[N]);
        }
        
    }
}

// Compute Factorial

// Given a number N, print N!.

// Input Format
// The first line of input contains T - number of test cases. It's followed by T lines, each containing a single number N.

// Output Format
// For each test case, print N!. Since the result can be very large, print N! % 1000000007 [1e9+7].

// Constraints
// 1 <= T <= 106
// 0 <= N <= 106

// Example
// Input
// 3
// 5
// 20
// 50

// Output
// 120
// 146326063
// 318608048

// Explanation

// Self Explanatory
