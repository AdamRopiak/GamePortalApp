package com.gameportalapp.domain.userregister;



import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryUserRegisterRepository implements UserRegisterRepository {
    ConcurrentHashMap<Long, User> db = new ConcurrentHashMap<>();
    AtomicInteger index = new AtomicInteger(1);

    @Override
    public User save(User user) {
        if(user.getUserId() == null){
            long index = this.index.getAndIncrement();
            user.setUserId(index);
            db.put(index, user);
        }
        else {
            db.put(user.getUserId(), user);
        }
        return user;
    }

    @Override
    public User findByEmail(String email) {
        return null;
    }

    @Override
    public boolean existsByEmail(String email) {
        return db.values().stream()
                .anyMatch(user -> user.getEmail().equals(email));
    }
}
