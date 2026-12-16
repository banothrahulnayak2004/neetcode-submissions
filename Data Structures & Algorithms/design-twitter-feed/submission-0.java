class Twitter {
    private static int timestamp = 0;
    private static class Tweet {
        int id;
        int time;
        Tweet next;
        Tweet(int id, int time) {
            this.id = id;
            this.time = time;
        }
    }
    private Map<Integer, Set<Integer>> following;
    private Map<Integer, Tweet> tweets;
    public Twitter() {
        following = new HashMap<>();
        tweets = new HashMap<>();
    }
    public void postTweet(int userId, int tweetId) {
        Tweet newTweet = new Tweet(tweetId, timestamp++);
        newTweet.next = tweets.get(userId);
        tweets.put(userId, newTweet);
    }
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> feed = new ArrayList<>();
        Set<Integer> users = new HashSet<>();
        users.add(userId);
        if (following.containsKey(userId)) {
            users.addAll(following.get(userId));
        }
        PriorityQueue<Tweet> pq = new PriorityQueue<>((a, b) -> b.time - a.time);
        for (int u : users) {
            Tweet head = tweets.get(u);
            if (head != null) {
                pq.offer(head);
            }
        }
        while (!pq.isEmpty() && feed.size() < 10) {
            Tweet curr = pq.poll();
            feed.add(curr.id);
            if (curr.next != null) {
                pq.offer(curr.next);
            }
        }
        return feed;
    }
    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) {
            return;
        }
        following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    public void unfollow(int followerId, int followeeId) {
        if (following.containsKey(followerId)) {
            following.get(followerId).remove(followeeId);
        }
    }
}