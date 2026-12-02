class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int l=nums1.length+nums2.length;
        int n=0;
        int n1=0;
        int n2=0;
        int count=-1;
        int ans=0;
        int m=-1;
        int k=-1;
        int ans1=0;
        int ans2=0;
        if(l%2==0){
            m=l/2;
            k=m-1;
            while(n1<nums1.length && n2<nums2.length){
                if(nums1[n1]>=nums2[n2]){
                    count++;
                    if(count==k){
                        ans1=nums2[n2];
                    }
                    if(count==m){
                        ans2=nums2[n2];
                         break;
                    }
                    n2++;
                }else{
                    count++;
                    if(count==k){ans1=nums1[n1];
                    }
                    if(count==m){
                        ans2=nums1[n1];
                        break;
                    }
                    n1++;
                }
            }
            
            while(count!=m){
                    while(n1<nums1.length){
                         count++;
                          if(count==k){ans1=nums1[n1];}
                    if(count==m){
                        ans2=nums1[n1];
                        break;
                    }
                    n1++;
                    }
                   while(n2<nums2.length){
                        count++;
                    if(count==k){ans1=nums2[n2];}
                    if(count==m){
                        ans2=nums2[n2];
                         break;
                    }
                    n2++;
                   } 
                }
           double ansss= (double)((double)ans1+ans2)/2;
         return ansss;
        }else{
           n=l/2;
           while(n1<nums1.length && n2<nums2.length){
            if(nums1[n1]>=nums2[n2]){
                count++;
                ans=nums2[n2];
                n2++;
            }else{
                count++;
                ans=nums1[n1];
                n1++;
            }
            if(count==n){
                break;
            }
           }
           if(count!=n){
            while(nums1.length>n1){
                count++;
                ans=nums1[n1];
                n1++;
                if(count==n){
                break;
            }}
            while(nums2.length>n2){
                count++;
                ans=nums2[n2];
                n2++;
                if(count==n){
                break;
            }
            

           }}
        }
  return ans;
    }
}