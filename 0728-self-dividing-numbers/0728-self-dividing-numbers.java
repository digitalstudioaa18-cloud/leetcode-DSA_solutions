class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = left; i <= right; i++)
        {
            if(check(i))
            list.add(i);
        }
        return list;
    }
    static boolean check(int n)
    {
        for(int i = n; i != 0; i /= 10)
        {
            int d = i % 10;
            if(d == 0)
            return false;
            if(n % d == 0)
            continue;
            return false;
        }
        return true;
    }
}