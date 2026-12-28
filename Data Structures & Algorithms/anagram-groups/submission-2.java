class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans= new ArrayList<>();
        
        Set<String> set= new HashSet<>();

        for(int i=0;i<strs.length;i++)
        {
            if(!set.isEmpty() && set.contains(strs[i]))
            {
                continue;
            }

                int[] ch= new int[26];
                String str= strs[i];
                set.add(str);
                for(char c: str.toCharArray())
                {
                    ch[c-'a']++;
                }

                // Map< String, List<String>> map= new HashMap<>();
                // map.put(k1, new ArrayList<>());
                
                List<String> list= new ArrayList<>();
                list.add(str);

                for(int j=i+1;j<strs.length;j++)
                {
                    int[] t= Arrays.copyOf(ch,ch.length);
                    if(strs[j].length()== str.length())
                    {
                        String str2= strs[j];
                        for(char c2: str2.toCharArray())
                        {
                            t[c2-'a']--;
                        }
                        
                        int f=1;
                        for(int m=0;m<26;m++)
                        {
                            if(t[m]>0)
                            {
                                f=0;
                                break;
                            }
                        }

                        if(f==1)
                        {
                           list.add(str2);
                           set.add(str2);
                        }
                    }

                }
                ans.add(new ArrayList<>(list));

            
            
        }
        return ans;        
    }
}
