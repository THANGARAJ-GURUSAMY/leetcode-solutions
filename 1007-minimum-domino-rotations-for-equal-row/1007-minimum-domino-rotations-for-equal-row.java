
class Solution {
    public int minDominoRotations(int[] tops, int[] bottoms) {
        int c1=0;
        int c2=0;
        int target=tops[0];

        for(int i=0;i<tops.length;i++)
        {
            if(tops[i]!=target && bottoms[i]!=target)
            {
                c1=-1;
                c2=-1;
                break;
            }

            if(tops[i]!=target)
                c1++;

            if(bottoms[i]!=target)
                c2++;
        }

        if(c1==-1)
        {
            c1=0;
            c2=0;
            target=bottoms[0];

            for(int i=0;i<tops.length;i++)
            {
                if(tops[i]!=target && bottoms[i]!=target)
                {
                    c1=-1;
                    c2=-1;
                    break;
                }

                if(tops[i]!=target)
                    c1++;

                if(bottoms[i]!=target)
                    c2++;
            }
        }

        if(c1==-1)
            return -1;

        return Math.min(c1,c2);
    }
}
