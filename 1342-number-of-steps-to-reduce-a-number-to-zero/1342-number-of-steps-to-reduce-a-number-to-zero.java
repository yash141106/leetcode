class Solution {
    public int numberOfSteps(int num) {
        return step(num,1);
    }
    int step(int num,int i){
        if(num==0){
            return 0;
        }
        if(num==1){
            return i;
        }
        else if(num%2==0){
            return step(num/2,i+1);
        }
        else{
            return step(num-1,i+1);
        }
    }
}