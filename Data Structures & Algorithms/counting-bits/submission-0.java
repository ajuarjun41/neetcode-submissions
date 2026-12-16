class Solution {
    public int[] countBits(int n) {

        int[] output = new int [n+1];

        for(int i=0;i<=n;i++){
          output[i] = countOnes(i);
        }

        return output;
        
    }


    public int countOnes(int n){
      int count =0;
      while(n>0){
        count = count + n%2;
        n=n/2;
      }
      return count;

    }
}
