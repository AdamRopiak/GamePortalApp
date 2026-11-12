package com.gameportalapp.domain.userlognandregister;



import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class InMemoryUserLoginAndRegisterRepository implements UserLoginAndRegisterRepository{
    ConcurrentHashMap<Long, User> db = new ConcurrentHashMap<>();
    AtomicInteger index = new AtomicInteger(1);

}
