package com.example.infrastructure.config;

import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.boot.autoconfigure.data.redis.RedisProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class RedissonConfig {

    @Bean
    public RedissonClient redissonClient(RedisProperties redisProperties) {
        Config config = new Config();
        
        if (redisProperties.getSentinel() != null) {
            // Sentinel mode
            List<String> nodes = redisProperties.getSentinel().getNodes();
            String[] sentinelAddresses = nodes.stream()
                    .map(node -> node.startsWith("redis://") ? node : "redis://" + node)
                    .toArray(String[]::new);
            
            config.useSentinelServers()
                    .setMasterName(redisProperties.getSentinel().getMaster())
                    .addSentinelAddress(sentinelAddresses)
                    .setPassword(redisProperties.getPassword())
                    .setDatabase(redisProperties.getDatabase());
        } else {
            // Single node mode (for local development)
            String address = "redis://" + redisProperties.getHost() + ":" + redisProperties.getPort();
            config.useSingleServer()
                    .setAddress(address)
                    .setPassword(redisProperties.getPassword())
                    .setDatabase(redisProperties.getDatabase());
        }
        
        return Redisson.create(config);
    }
}
