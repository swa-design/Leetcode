class Solution {
public:
    vector<int> getOrder(vector<vector<int>>& tasks) {
        int n = tasks.size();

        vector<array<long long, 3>> v;

        for (int i = 0; i < n; i++) {
            v.push_back({tasks[i][0], tasks[i][1], i});
        }

        sort(v.begin(), v.end());

        priority_queue<
            array<long long, 2>,
            vector<array<long long, 2>>,
            greater<array<long long, 2>>
        > pq;

        vector<int> ans;
        long long time = 0;
        int i = 0;

        while (i < n || !pq.empty()) {

            if (pq.empty() && time < v[i][0]) {
                time = v[i][0];
            }

            while (i < n && v[i][0] <= time) {
                pq.push({v[i][1], v[i][2]});
                i++;
            }

            auto task = pq.top();
            pq.pop();

            time += task[0];
            ans.push_back(task[1]);
        }

        return ans;
    }
};
