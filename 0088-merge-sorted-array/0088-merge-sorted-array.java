import java.util.Arrays;
class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
    //     int arr[]=new int[m+n];
    //     for(int i=0;i<m;i++){
    //         arr[i]=nums1[i];
    //     }
    //     for(int j=0;j<n;j++){
    //         arr[m+j]=nums2[j];
    //     }
    //     Arrays.sort(arr);
    //    for(int i=0;i<arr.length;i++){
    //    nums1[i]=arr[i];
    //    }

//     int j=m;
//     for(int i=0;i<n;i++){
//         nums1[j]=nums2[i];
//         j++;
//     }
// // Arrays.sort(nums1);
//     for(int i=0;i<nums1.length;i++){
//         for(j=i+1;j<nums1.length;j++){
//             if(nums1[j]<nums1[i]){
//                 int temp=nums1[j];
//                 nums1[j]=nums1[i];
//                 nums1[i]=temp;
//             }
//         }
//     }

    int i=m-1;
    int j=n-1;
    int k=nums1.length-1;
    while(i>=0 && j>=0){
        if(nums1[i]>nums2[j]){
            nums1[k]=nums1[i];
            i--;
            k--;
        }
        else{
            nums1[k]=nums2[j];
            j--;
            k--;
        }
    }
    while(j>=0){
        nums1[k]=nums2[j];
        j--;
        k--;
    }


    }
}