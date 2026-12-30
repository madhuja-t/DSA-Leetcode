class Solution {
    public String kthDistinct(String[] arr, int k) {
        for(int i=0;i<arr.length;i++){
            int c=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i].equals(arr[j])){
                    c++;
                }
            }
            if(c==1){
                k--;
                if(k==0)return arr[i];
            }
        }
        return "";
    }
}