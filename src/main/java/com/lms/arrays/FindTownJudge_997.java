package com.lms.arrays;

public class FindTownJudge_997 {
    public static int findJudge(int n, int[][] trust) {

        int[] counter = new int[n+1];

        for(int i=0; i<trust.length; i++){
            counter[trust[i][0]]--;
            counter[trust[i][1]]++;
        }

        for(int i=1; i<n+1; i++){
            if(counter[i]==n-1){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[][] trust = new int[][]{{1,3},{2,3}};
        System.out.println(findJudge(3,trust));
    }
}