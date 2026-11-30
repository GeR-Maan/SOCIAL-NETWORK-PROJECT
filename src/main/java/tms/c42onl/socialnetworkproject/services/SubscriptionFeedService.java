package tms.c42onl.socialnetworkproject.services;

import tms.c42onl.socialnetworkproject.models.PostCard;
import tms.c42onl.socialnetworkproject.storages.JdbcSubscriptionFeedStorage;

import java.util.List;

public class SubscriptionFeedService {
    private final JdbcSubscriptionFeedStorage storage;
    private final PostFeedService postFeedService;

    public SubscriptionFeedService(JdbcSubscriptionFeedStorage storage, PostFeedService postFeedService) {
        this.storage = storage;
        this.postFeedService = postFeedService;
    }

    public List<PostCard> getFeed(long subscriberId) {
        return postFeedService.enrichCards(storage.findBySubscriberId(subscriberId));
    }
}
