class Solution {
    public int secondHighest(String s) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch))sb.append(ch);
        }
        char[]str=sb.toString().toCharArray();
        Arrays.sort(str);
        for (int i=str.length-2; i>=0;i--) {
            if (str[i]<str[str.length-1]) {
                return str[i]-'0';
            }
        }
        return -1;
    }
}