class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        //step 1: Array sort

        Arrays.sort(nums);
        int n= nums.length;
        List<List<Integer>> ans= new ArrayList<>();

        //iterate for each index except the last two 

        for(int i=0;i<n-2;i++)
        {
            if(i>0 && nums[i]==nums[i-1])
            {
                continue;
            }

            int target= -nums[i];
            int p=i+1, q=n-1;

            List<Integer> temp= new ArrayList<>();
            while(p<q)
            {
                if(target == nums[p]+nums[q])
                {
                    temp.clear();

                    temp.addAll(List.of(nums[i], nums[p], nums[q]));
                    ans.add(new ArrayList<>(temp));
                    p++;
                    q--;

                    while(p<q && nums[p]==nums[p-1])
                    {
                        p++;
                    }
                    while(p<q && nums[q]== nums[q+1])
                    {
                        q--;
                    }

                }
                else if( target> nums[p]+nums[q])
                {
                    p++;
                }
                else {
                    q--;
                }
            }
        }

        return ans;
        
    }
}
