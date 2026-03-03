package com.gautam.dp;

public class DPTest {


    public static void main(String[] args) {


        System.out.println( fib(10)) ;
        System.out.println(dpFib(10));

    }


    static  int dpFib(int a){

        int [] dp = new int[a+1];
        dp[0] =0 ;
        dp[1]=1;

        for(int i=2 ; i<=a ; i++)
            dp[i]=dp[i-2] +dp[i-1];

        return dp[a];

    }


    static  int fib(int a )
    {

        int prev =0;
        int curr=1 ;
        int ans=0;
        for(int i=2; i<=a ;i++)
        {
            ans=prev+curr;

            prev=curr;
            curr=ans;
        }

        return ans;
    }

}
