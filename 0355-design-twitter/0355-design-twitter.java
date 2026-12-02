class Tweet{
    int id;
    int time;
    Tweet next;

    public Tweet(int id,int time){
        this.id = id;
        this.time = time;
        this.next = null;
    }
}

class Twitter {

    private int clock;
    private HashMap<Integer, Tweet> tweets;
    private HashMap<Integer, HashSet<Integer>> following;

    public Twitter() {
        clock = 0;
        tweets = new HashMap<>();
        following = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        Tweet x = new Tweet(tweetId, clock++);
        if(tweets.containsKey(userId)){
            x.next = tweets.get(userId);
        }
        tweets.put(userId,x);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(b.time,a.time)
        ); 

        if(tweets.containsKey(userId)) pq.add(tweets.get(userId));

        if(following.containsKey(userId)){
            for(int id: following.get(userId)){
                if(tweets.containsKey(id))
                    pq.add(tweets.get(id));
            }
        }
        List<Integer> ans = new ArrayList<>();
        while(!pq.isEmpty() && ans.size()<10){
            ans.add(pq.peek().id);
            Tweet x = pq.poll();
            if(x.next!=null)
                pq.add(x.next);
        }
        return ans;
    }
    
    public void follow(int followerId, int followeeId) {
        if(followerId == followeeId) return;
        following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(following.containsKey(followerId))
            following.get(followerId).remove(followeeId);
    }
}

/**
 * Your Twitter object will be instantiated and called as such:
 * Twitter obj = new Twitter();
 * obj.postTweet(userId,tweetId);
 * List<Integer> param_2 = obj.getNewsFeed(userId);
 * obj.follow(followerId,followeeId);
 * obj.unfollow(followerId,followeeId);
 */