package tms.c42onl.socialnetworkproject.storages;

import tms.c42onl.socialnetworkproject.models.Subscription;
import tms.c42onl.socialnetworkproject.models.User;

import java.util.List;
import java.util.Optional;

public interface SubscriptionStorage {
    void save(Subscription subscription);

    void delete(Long subscriberId, Long authorId);

    Optional<Subscription> findByUsers(Long subscriberId, Long authorId);

    Optional<Subscription> findById(Long id);

    int countSubscribers(Long authorId);

    List<User> findSubscribersByAuthorId(Long authorId);

    List<Long> findAuthorIdBySubscriberId(Long subscriberId);
}
