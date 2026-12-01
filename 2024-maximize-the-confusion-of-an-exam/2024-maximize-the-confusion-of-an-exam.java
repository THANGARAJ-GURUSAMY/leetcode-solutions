
class Solution {
    public int maxConsecutiveAnswers(String answerKey, int k) {
        int max = 0;
        int i = 0;
        int count = 0;

        for(int j = 0; j < answerKey.length(); j++)
        {
            if(answerKey.charAt(j) == 'F')
            {
                count++;
            }

            while(count > k)
            {
                if(answerKey.charAt(i) == 'F')
                {
                    count--;
                }
                i++;
            }

            max = Math.max(max, j - i + 1);
        }

        i = 0;
        count = 0;

        for(int j = 0; j < answerKey.length(); j++)
        {
            if(answerKey.charAt(j) == 'T')
            {
                count++;
            }

            while(count > k)
            {
                if(answerKey.charAt(i) == 'T')
                {
                    count--;
                }
                i++;
            }

            max = Math.max(max, j - i + 1);
        }

        return max;
    }
}
