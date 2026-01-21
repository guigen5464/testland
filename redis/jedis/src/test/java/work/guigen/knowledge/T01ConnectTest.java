package work.guigen.knowledge;

import redis.clients.jedis.*;
import redis.clients.jedis.csc.Cache;
import redis.clients.jedis.csc.CacheConfig;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.HashSet;
import java.util.Set;

/**
 * https://redis.io/docs/latest/develop/clients/jedis/connect/
 */
public class T01ConnectTest {
    public static void main(String[] args) {
        RedisClient jedis = RedisClient.create(RedisTestConstants.host);

        // Code that interacts with Redis...
        String res1 = jedis.set("bike:1", "Deimos");
        System.out.println(res1); // OK

        String res2 = jedis.get("bike:1");
        System.out.println(res2); // Deimos


        jedis.close();
    }

    public void connectToCluster() {
        Set<HostAndPort> jedisClusterNodes = new HashSet<HostAndPort>();
        jedisClusterNodes.add(new HostAndPort("127.0.0.1", 7379));
        jedisClusterNodes.add(new HostAndPort("127.0.0.1", 7380));
        RedisClusterClient jedis = RedisClusterClient.create(jedisClusterNodes);
    }


    public void connectWithSSl() throws GeneralSecurityException, IOException {
        HostAndPort address = new HostAndPort("my-redis-instance.cloud.redislabs.com", 6379);

        SSLSocketFactory sslFactory = createSslSocketFactory(
                "./truststore.jks",
                "secret!", // use the password you specified for keytool command
                "./redis-user-keystore.p12",
                "secret!" // use the password you specified for openssl command
        );

        JedisClientConfig config = DefaultJedisClientConfig.builder()
                .ssl(true).sslSocketFactory(sslFactory)
                .user("default") // use your Redis user. More info https://redis.io/docs/latest/operate/oss_and_stack/management/security/acl/
                .password("secret!") // use your Redis password
                .build();

        RedisClient jedis = RedisClient.builder()
                .hostAndPort(address)
                .clientConfig(config)
                .build();
        jedis.set("foo", "bar");
        System.out.println(jedis.get("foo")); // prints bar
    }

    private static SSLSocketFactory createSslSocketFactory(
            String caCertPath, String caCertPassword, String userCertPath, String userCertPassword)
            throws IOException, GeneralSecurityException {

        KeyStore keyStore = KeyStore.getInstance("pkcs12");
        keyStore.load(new FileInputStream(userCertPath), userCertPassword.toCharArray());

        KeyStore trustStore = KeyStore.getInstance("jks");
        trustStore.load(new FileInputStream(caCertPath), caCertPassword.toCharArray());

        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
        trustManagerFactory.init(trustStore);

        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance("PKIX");
        keyManagerFactory.init(keyStore, userCertPassword.toCharArray());

        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(keyManagerFactory.getKeyManagers(), trustManagerFactory.getTrustManagers(), null);

        return sslContext.getSocketFactory();
    }

    public void clientSideCaching(){
        HostAndPort endpoint = new HostAndPort("localhost", 6379);

        DefaultJedisClientConfig config = DefaultJedisClientConfig
                .builder()
                .password("secretPassword")
                .protocol(RedisProtocol.RESP3)
                .build();

        CacheConfig cacheConfig = CacheConfig.builder().maxSize(1000).build();

        RedisClient client = RedisClient.builder()
                .hostAndPort(endpoint)
                .clientConfig(config)
                .cacheConfig(cacheConfig)
                .build();

    }

    public void removeFromCache(RedisClient client){
        client.hget("person:1", "name");    // Read from the server
        client.hget("person:1", "name");    // Read from the cache

        client.hget("person:2", "name");    // Read from the server
        client.hget("person:2", "name");    // Read from the cache

        Cache myCache = client.getCache();
        myCache.deleteByRedisKey("person:1");
        // clear all
//        myCache.flush();
        client.hget("person:1", "name");    // Read from the server
        client.hget("person:1", "name");    // Read from the cache

        client.hget("person:2", "name");    // Still read from the cache
    }

}
