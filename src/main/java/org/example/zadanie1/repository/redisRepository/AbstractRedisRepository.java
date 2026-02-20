package org.example.zadanie1.repository.redisRepository;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import org.example.zadanie1.repository.IRepository;
import redis.clients.jedis.*;

import java.io.IOException;
import java.io.InputStream;
import java.util.MissingResourceException;
import java.util.Properties;
import java.util.ResourceBundle;

public abstract class AbstractRedisRepository<T> implements IRepository<T>, AutoCloseable {
    private static JedisPooled pool;
    private static Jsonb jsonb = JsonbBuilder.create();
    private static final Properties props = new Properties();

    private static String host;
    private static int  port;

    static {
        ResourceBundle resourceBundle = ResourceBundle.getBundle("redis");
        try {
            host = resourceBundle.getString("host");
        } catch (NullPointerException | MissingResourceException | ClassCastException e) {
            host = "localhost";
        }

        try {
            port = Integer.parseInt(resourceBundle.getString("port"));
        } catch (NumberFormatException | NullPointerException | MissingResourceException | ClassCastException e) {
            port = 6379;
        }
    }

    public AbstractRedisRepository() {
        initConnecton();
    }

    public void initConnecton(){
        JedisClientConfig clientConfig = DefaultJedisClientConfig.builder().build();
        pool = new JedisPooled(new HostAndPort(host, port), clientConfig);
    }

    private boolean checkConnection(){
        try{
            return ("PONG".equals(pool.ping()));
        } catch (RuntimeException e) {
            return false;
        }
    }

    public void clearCashe(){
        try  {
            pool.flushDB();
        } catch (Exception e) {
            throw new RuntimeException("Failed to flush Redis DB", e);
        }
    }
    @Override
    public void close() throws Exception {
        pool.close();
    }

    public static JedisPooled getPool() {
        return pool;
    }

    public static Jsonb getJsonb() {
        return jsonb;
    }
}