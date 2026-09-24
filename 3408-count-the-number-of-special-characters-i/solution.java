class Solution {
    public int numberOfSpecialChars(String word) {
        int arr[]=new int[26];
        int cnt=0;
        for(char c: word.toCharArray()){
            if(Character.isUpperCase(c) && arr[c-'A']!=-1){
                if(arr[c-'A']==0) arr[c-'A']=2;
                else if(arr[c-'A']==1){
                    cnt+=1;
                    arr[c-'A']=-1;
                }
            }else if(Character.isLowerCase(c) && arr[c-'a']!=-1){
                if(arr[c-'a']==2){
                    cnt+=1;
                    arr[c-'a']=-1;
                }
                else{
                    arr[c-'a']=1;
                }
            }
        }
        return cnt;
    }
}
