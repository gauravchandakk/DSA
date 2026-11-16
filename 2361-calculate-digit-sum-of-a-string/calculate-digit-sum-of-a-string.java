class Solution {
    public String digitSum(String s, int k) {
        if(s.length()<=k){
            return s;
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i+=k){
            int j=0;
            int sum=0;
            while(i+j<s.length() && j<k){
                sum+=(int)(s.charAt(i+j)-'0');
                j++;
            }
            sb.append(sum);
        }

        return digitSum(sb.toString(),k);
    }
    
}