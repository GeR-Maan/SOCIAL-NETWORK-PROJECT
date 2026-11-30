package tms.c42onl.socialnetworkproject.storages;

import tms.c42onl.socialnetworkproject.config.JDBCManager;
import tms.c42onl.socialnetworkproject.models.AuthorView;
import tms.c42onl.socialnetworkproject.models.PostCard;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class JdbcSubscriptionFeedStorage {
    private static final String SELECT_FEED = """
            SELECT p.id, p.author_id, p.created_at, p.text,
                   COALESCE(
                       NULLIF(TRIM(COALESCE(u.first_name, '') || ' ' || COALESCE(u.last_name, '')), ''),
                       'Пользователь'
                   ) AS display_name
            FROM subscriptions s
            JOIN posts p ON p.author_id = s.author_id
            JOIN users u ON u.id = p.author_id
            WHERE s.subscriber_id = ?
            ORDER BY p.created_at DESC, p.id DESC
            """;

    private final JDBCManager jdbcManager;

    public JdbcSubscriptionFeedStorage(JDBCManager jdbcManager) {
        this.jdbcManager = jdbcManager;
    }

    public List<PostCard> findBySubscriberId(long subscriberId) {
        return jdbcManager.executeWithResult(connection -> {
            try (PreparedStatement statement = connection.prepareStatement(SELECT_FEED)) {
                statement.setLong(1, subscriberId);
                try (ResultSet result = statement.executeQuery()) {
                    List<PostCard> cards = new ArrayList<>();
                    while (result.next()) {
                        AuthorView author = new AuthorView(
                                result.getLong("author_id"), result.getString("display_name"), null);
                        cards.add(new PostCard(
                                result.getLong("id"),
                                author,
                                result.getObject("created_at", LocalDateTime.class),
                                result.getString("text"),
                                List.of(), 0, 0, 0
                        ));
                    }
                    return cards;
                }
            }
        });
    }
}
