class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        /*int count = 0;
        for(int i=0;i<arr1.length;i++){
            boolean far = true;
            for(int j=0;j<arr2.length;j++){
                if(Math.abs(arr1[i]-arr2[j]) <= d){
                    far = false;
                    break;
                }
            }
            if(far){
                count++;
            }
        }
        return count;*/
        Arrays.sort(arr2);
        int count = 0;
        for(int num:arr1){
            int left = 0;
            int right = arr2.length-1;
            boolean far = true;
            while(left <= right){
                int mid = left + (right-left)/2;
                if(arr2[mid] >= num-d && arr2[mid] <= num+d){
                    far = false;
                    break;
                }
                else if(arr2[mid] < num-d){
                    left = mid+1;
                }
                else{
                    right = mid-1;
                }
            }
            if(far){
                count++;
            }
        }
        return count;
    }
}