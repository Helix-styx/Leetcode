class Solution {
    public int findJudge(int n, int[][] trust) {
        if (n==1) return n;
        int[] score = new int[n+1];
        for(int[] rel: trust){
            score[rel[0]]--;
            score[rel[1]]++;
        }
        for(int i =0; i<=n; i++)
            if(score[i]==n-1) return i;
        return -1;
    }
}