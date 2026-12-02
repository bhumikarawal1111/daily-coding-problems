class Solution {
    public int singleNonDuplicate(int[] arr) {
        int n = arr.length;
        int st = 0, end = n-1;
        //edge case if only 1 elem in arr
        if(n==1){
            return arr[0];
        }

        while(st<=end){

            int mid = st+(end - st)/2;
            //edge cases when more than 1 element in arr
            if(mid ==0 && arr[0] != arr[1])return arr[mid];
            if(mid == n-1 && arr[n-1] != arr[n-2])return arr[mid];
            //
            if(arr[mid] != arr[mid+1] && arr[mid]  != arr[mid-1]) return arr[mid];

            else{
                if(mid %2 == 0){
                    //even elements at both sides
                    if(arr[mid] == arr[mid-1]){
                        end = mid-1;
                    }
                    else{
                        st = mid+1;
                    }

                }else{
                    if(arr[mid] == arr[mid-1]){
                        st = mid+1;
                    }
                    else{
                        end = mid-1;
                    }
                }
            }
        }
        return -1;
    }
}