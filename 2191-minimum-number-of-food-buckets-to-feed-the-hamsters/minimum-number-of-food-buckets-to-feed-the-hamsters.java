class Solution {
    public int minimumBuckets(String hamsters) {
        int count=0;
        int prev=0;
        for(int i=0;i<hamsters.length();i++){
            if(hamsters.charAt(i)=='H' && i==0){
                

                if(hamsters.length()==1 || hamsters.charAt(i+1)!='.')
                return -1;
                count++;
                i++;
            }
            else if(hamsters.charAt(i)=='H' && i==hamsters.length()-1){
                if(hamsters.charAt(i-1)!='.')
                return -1;
                if(hamsters.length()>2 && hamsters.charAt(i-2)=='H'&& prev!=count)
                return count;
                count++;
            }
            else if(hamsters.charAt(i)=='H'){
                if(hamsters.charAt(i+1)!='.' && hamsters.charAt(i-1)!='.'  )
                return -1;
                if(prev!=count){
                    prev=count;
                }
                else if(hamsters.charAt(i+1)=='.'){
                    count++;
                    i++;
                    
                }
                else{
                    count++;
                    prev=count;
                }
            }
            else{
                prev=count;
            }
        }
            return count;
    }
}