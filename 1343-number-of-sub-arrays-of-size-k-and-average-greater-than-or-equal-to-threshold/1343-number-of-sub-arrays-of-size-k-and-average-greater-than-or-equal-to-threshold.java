class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int sum=0;
        int count=0;
        for(int i=0;i<k;i++){    //chooses the window of size k
            sum+=arr[i];
        }
        if(sum/(double)k>=threshold){   //condition
            count++;
        }
        for(int i=k;i<arr.length;i++){
            sum=sum-arr[i-k]+arr[i];   //new window slide
            if(sum/(double)k>=threshold)
                count++;
        }
        return count;
    }
}