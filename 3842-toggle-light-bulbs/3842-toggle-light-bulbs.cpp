class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        vector<bool>isOn(101,0);
        for(int i:bulbs)
        {
            isOn[i]=!isOn[i];
        }
        vector<int>res;
        for(int i=1;i<=100;i++)
        {
            if(isOn[i])res.push_back(i);
        }
        return res;
    }
};

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna