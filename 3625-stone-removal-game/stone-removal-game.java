class Solution {
    public boolean canAliceWin(int n) {
        int a = 10;
        int i=1;
        while(n>=0){
            n-=a;
            a--;
            i++;
        }
        if(i%2==0) return false;
        else return true;
    }
}