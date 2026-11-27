package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
//import org.springframework.data.redis.serializer.json.GenericJacksonJsonRedisSerializer; // Spring Data Redis 4.x 的 Jackson 3 序列化器

// 如果你需要精细控制连接池 (例如开启 TCP Keepalive)，取消下面相关的 import 注释
// import io.lettuce.core.ClientOptions;
// import io.lettuce.core.SocketOptions;
// import org.springframework.boot.autoconfigure.data.redis.LettuceClientConfigurationBuilderCustomizer;
// import org.springframework.data.redis.connection.lettuce.LettuceClientConfiguration;
// import java.time.Duration;

@Configuration
public class RedisConfig {

    /**
     * 核心：配置 RedisTemplate 的序列化机制。
     * Key 使用 String 序列化，便于在 redis-cli 中直接阅读。
     * Value 使用 GenericJacksonJsonRedisSerializer (Jackson 3)，以 JSON 格式存储，跨语言可读。
     */
    @Bean
    public RedisTemplate<String, Object> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);

        // Key 序列化器
        StringRedisSerializer stringSerializer = new StringRedisSerializer();
        template.setKeySerializer(stringSerializer);
        template.setHashKeySerializer(stringSerializer);

        // Value 序列化器：Spring Data Redis 4.x (Jackson 3) 专用
        // 注意：它默认不写入类型信息 (@class)。如果你的缓存对象在反序列化时需要还原具体类型，
        // 需要显式启用 default typing (见下方说明)。
        GenericJacksonJsonRedisSerializer jsonSerializer =
                GenericJacksonJsonRedisSerializer.builder().build();

        template.setValueSerializer(jsonSerializer);
        template.setHashValueSerializer(jsonSerializer);

        template.afterPropertiesSet();
        return template;
    }

    /**
     * (可选) 如果 application.yml 中的连接池配置不够用，或者你遇到了
     * "Lettuce connection closed by remote host" 之类的空闲连接被切断问题，
     * 可以通过此 Bean 来自定义连接工厂，开启 TCP Keepalive 和连接有效性检测。
     * 注意：一旦定义此 Bean，application.yml 中的部分 lettuce 配置可能会被覆盖。
     */
    /*
    @Bean
    public LettuceClientConfigurationBuilderCustomizer lettuceClientCustomizer() {
        return builder -> {
            builder.clientOptions(ClientOptions.builder()
                    .socketOptions(SocketOptions.builder()
                            .keepAlive(true) // 开启 TCP 保活
                            .keepAliveIdle(Duration.ofSeconds(30)) // 空闲 30s 后开始探测
                            .build())
                    .build());
            // 如需更激进的空闲连接驱逐策略，可继续在此处配置 poolConfig
        };
    }
    */
}