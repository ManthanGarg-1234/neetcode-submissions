class Solution {
    public boolean lemonadeChange(int[] bills) {
        int cnt5 = 0;
        int cnt10 = 0;
        int cnt20 = 0;
        for (int i = 0; i < bills.length; i++) {
            if (bills[i] == 5)
                cnt5++;
            else if (bills[i] == 10) {
                cnt10++;
                cnt5--;
                if (cnt5 < 0)
                    return false;
            } else if (bills[i] == 20) {
                cnt20++;
                if (cnt10 > 0 && cnt5 > 0) {
                    cnt5--;
                    cnt10--;
                } else if (cnt5 >= 3)
                    cnt5 -= 3;
                else
                    return false;
            }
        }
        return true;
    }
}