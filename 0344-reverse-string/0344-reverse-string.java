class Solution {
    public void reverseString(char[] s) {
        int n = s.length;
        int i=0;
        re(s,n,i);
    }
    void re(char[] s,int n,int i){
        if(i<n/2){
            swap(s,i,n-i-1);
            re(s, n, i + 1);
        }
    }
    void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}