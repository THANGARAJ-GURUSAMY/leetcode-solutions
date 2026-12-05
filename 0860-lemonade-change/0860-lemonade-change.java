class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five=0;
        int ten=0;
        int twenty=0;
        for(int t:bills)
        {
            if(t==5)
            {
                five++;
            }
            else if(t==10)
            {
                ten++;
                if(five==0)
                {
                    return false;
                }
                else
                {
                    five--;
                }
            }
            else
            {
                twenty++;
                if(ten==0&&five<3)
                {
                    return false;
                }
                else if(ten>0&&five>=1)
                {
                    ten--;
                    five--;
                }
                else if(five>=3)
                {
                    five-=3;
                }
                else
                {
                    return false;
                }
            }
        }
        return true;
    }
}