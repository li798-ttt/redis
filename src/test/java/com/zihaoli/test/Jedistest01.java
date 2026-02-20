package com.zihaoli.test;

import com.zihaoli.jedis.util.JedisConnectionFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import redis.clients.jedis.Jedis;

public class Jedistest01 {
    private Jedis jedis;

    @BeforeEach
    void setUp() {
        jedis = JedisConnectionFactory.getJedis();
        jedis.auth("123456");
        jedis.select(0);
    }

    @Test
    void test01() {
        jedis.set("name", "张三");
        System.out.println(jedis.get("name"));
    }

    @Test
    void test02() {
        jedis.hset("user:1", "name", "张三");
        jedis.hset("user:1", "age", "18");
        jedis.hset("user:1", "sex", "男");
        System.out.println(jedis.hgetAll("user:1"));
    }





    @AfterEach
    void tearDown() {
        if (jedis != null) {
            jedis.close();
        }
    }

}
