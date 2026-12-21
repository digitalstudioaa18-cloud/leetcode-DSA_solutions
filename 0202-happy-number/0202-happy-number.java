class Solution {
    public boolean isHappy(int n) {
        int slow = n, fast = n;
        do{
            slow = sqsum(slow);
            fast = sqsum(sqsum(fast));
        } while(slow != fast);
        return slow == 1;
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