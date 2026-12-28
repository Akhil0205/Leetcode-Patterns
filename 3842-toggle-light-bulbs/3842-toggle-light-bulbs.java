class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] isOn=new boolean[101];
        for(int i:bulbs)
        {
            isOn[i]=!isOn[i];
        }
        List<Integer>res=new ArrayList<>();
        for(int i=1;i<=100;i++)
        {
            if(isOn[i]) res.add(i);
        }
        
    return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna