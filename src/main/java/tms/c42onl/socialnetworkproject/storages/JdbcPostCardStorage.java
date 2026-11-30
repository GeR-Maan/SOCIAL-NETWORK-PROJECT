package tms.c42onl.socialnetworkproject.storages;

import tms.c42onl.socialnetworkproject.config.JDBCManager;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class JdbcPostCardStorage implements PostCardStorage {

    private static final String SELECT_BY_AUTHOR = """
            SELECT p.id AS post_id,
                   p.author_id,
                   p.text,
                   p.created_at,
                   COALESCE(
                       NULLIF(TRIM(COALESCE(u.first_name, '') || ' ' || COALESCE(u.last_name, '')), ''),
                       'Пользователь'
                   ) AS display_name
            FROM posts p
            JOIN users u ON u.id = p.author_id
            WHERE p.author_id = ?
            ORDER BY p.created_at DESC, p.id DESC
            """;

    private final JDBCManager jdbcManager;

    public JdbcPostCardStorage(JDBCManager jdbcManager) {
        this.jdbcManager = jdbcManager;
    }

    @Override
    public List<PostCardRow> findAuthorById(long authorId) {
        return jdbcManager.executeWithResult(connection -> {
            try (PreparedStatement statement = connection.prepareStatement(SELECT_BY_AUTHOR)) {
                statement.setLong(1, authorId);

                try (ResultSet result = statement.executeQuery()) {
                    List<PostCardRow> rows = new ArrayList<>();
                    while (result.next()) {
                        rows.add(new PostCardRow(
                                result.getLong("post_id"),
                                result.getLong("author_id"),
                                result.getString("text"),
                                result.getObject("created_at", LocalDateTime.class),
                                result.getString("display_name"),
                                null
                        ));
                    }
                    return rows;
                }
            }
        });
    }
}