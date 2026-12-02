class Solution 
{
    public List<String> letterCombinations(String digits) 
    {
        Map<Integer, String> keypad= new HashMap<>();
        char ch = 'a'; 
        for (int i = 2; i <= 9; i++) 
        {
            int count =3; 
            if(i==7 || i==9)
            {
                count=4;
            }
            StringBuilder letters = new StringBuilder();
            while (count != 0) 
            {
                letters.append(ch);
                ch++;
                count--;
            }
            keypad.put(i, letters.toString());
        }
        StringBuilder str=new StringBuilder();
        List<String> result=new ArrayList<>();
        if(digits.length()==0 || digits=="null")
        {
            return result;
        }
        generator(digits,str,result,keypad,0);
        return result ;
    }
    public void generator(String digits,StringBuilder str,List<String> result,Map<Integer, String> keypad,int index)
    {
        // if digit string is exhausted
        if(index==digits.length())
        {
            result.add(new String(str));
            return;
        }
        int digit=digits.charAt(index)-'0';  // generating the actual digit from String
        String letters=keypad.get(digit); // retrieving letters corresponding the digit
        // running the loop for the entire digits
        for(int i=0;i<letters.length();i++)
        {
            str.append(letters.charAt(i));
            generator(digits,str,result,keypad,index+1);
            str.deleteCharAt(str.length()-1);
        }
    }
}