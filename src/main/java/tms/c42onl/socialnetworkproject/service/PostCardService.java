package tms.c42onl.socialnetworkproject.service;

import tms.c42onl.socialnetworkproject.models.AuthorView;
import tms.c42onl.socialnetworkproject.models.PostCard;
import tms.c42onl.socialnetworkproject.services.PostFeedService;
import tms.c42onl.socialnetworkproject.storages.PostCardStorage;

import java.util.List;

public class PostCardService {
    private final PostCardStorage postCardStorage;
    private final PostFeedService postFeedService;

    public PostCardService(PostCardStorage postCardStorage, PostFeedService postFeedService) {
        this.postCardStorage = postCardStorage;
        this.postFeedService = postFeedService;
    }

    public List<PostCard> getAuthorPosts(long authorId) {
        List<PostCard> cards = postCardStorage.findAuthorById(authorId).stream()
                .map(row -> new PostCard(
                        row.id(),
                        new AuthorView(row.authorId(), row.authorDisplayName(), row.authorAvatarUrl()),
                        row.createdAt(),
                        row.text(),
                        List.of(),
                        0, 0, 0
                ))
                .toList();

        return postFeedService.enrichCards(cards);
    }
}