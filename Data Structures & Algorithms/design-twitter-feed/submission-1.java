class Twitter {
    Map<Integer, Set<Integer>> followMap;
    Map<Integer, List<int[]>> tweetMap;
    int count;
    public Twitter() {
        followMap = new HashMap<>();
        tweetMap = new HashMap<>();
        count = 0;
    }
    public void postTweet(int userId, int tweetId) {
        tweetMap.putIfAbsent(userId, new ArrayList<>());
        tweetMap.get(userId).add(new int[]{count, tweetId});
        count++;
    }
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> ans = new ArrayList<>();
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        Set<Integer> users = new HashSet<>();
        users.add(userId);
        if (followMap.containsKey(userId)) {
            users.addAll(followMap.get(userId));
        }
        for (int user : users) {
            List<int[]> tweets = tweetMap.get(user);
            if (tweets != null && !tweets.isEmpty()) {
                int index = tweets.size() - 1;
                pq.offer(new int[]{tweets.get(index)[0], tweets.get(index)[1], user, index - 1});
            }
        }
        while (!pq.isEmpty() && ans.size() < 10) {
            int[] cur = pq.poll();
            ans.add(cur[1]);
            if (cur[3] >= 0) {
                List<int[]> tweets = tweetMap.get(cur[2]);
                int index = cur[3];
                pq.offer(new int[]{tweets.get(index)[0], tweets.get(index)[1], cur[2], index - 1});
            }
        }
        return ans;
    }
    public void follow(int followerId, int followeeId) {
        followMap.putIfAbsent(followerId, new HashSet<>());
        followMap.get(followerId).add(followeeId);
    }
    public void unfollow(int followerId, int followeeId) {
        if (followMap.containsKey(followerId)) {
            followMap.get(followerId).remove(followeeId);
        }
    }
}