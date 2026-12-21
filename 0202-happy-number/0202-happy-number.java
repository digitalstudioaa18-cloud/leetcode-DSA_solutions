class Solution {
    public boolean isHappy(int n) {
        int s = sqsum(n);
        while(s > 9)
        s = sqsum(s);
        return s == 1 || s ==7;
    }
    static int sqsum(int n)
    {
        int s = 0;
        for(int i = n; i != 0; i /= 10)
        {
            s += (i % 10) * (i % 10);
        }
        return s;
    }
}