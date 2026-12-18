class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        
        List<List<Integer>> finalans=new ArrayList<>();
        List<Integer> li1=new ArrayList<>();
         List<Integer> li2=new ArrayList<>();
          List<Integer> ans1=new ArrayList<>();
           List<Integer> ans2=new ArrayList<>();
        for(int i=0;i<nums1.length;i++){
            li1.add(nums1[i]);
        }
        for(int i=0;i<nums2.length;i++){
            li2.add(nums2[i]);
        }
        for(int i=0;i<nums1.length;i++){
            if(!li2.contains(nums1[i]) && !ans1.contains(nums1[i])){
                ans1.add(nums1[i]);
            }

        }

         for(int i=0;i<nums2.length;i++){
            if(!li1.contains(nums2[i]) && !ans2.contains(nums2[i])){
                ans2.add(nums2[i]);
            }

        }
        finalans.add(ans1);
        finalans.add(ans2);
        return finalans;
    }
}