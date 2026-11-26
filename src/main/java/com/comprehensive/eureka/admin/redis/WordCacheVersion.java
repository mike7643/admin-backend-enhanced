package com.comprehensive.eureka.admin.redis;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

/**
 * 금칙어·허용어 Set이 바뀔 때마다 증가하는 버전.
 * 챗봇은 이 값이 바뀐 경우에만 로컬에 캐시한 필터를 다시 만든다.
 * Set을 먼저 갱신한 뒤 버전을 올려야, 새 버전을 본 쪽이 항상 새 Set을 읽는다.
 */
@Component
@RequiredArgsConstructor
public class WordCacheVersion {

    public static final String KEY = "badword:version";

    private final StringRedisTemplate redisTemplate;

    public void bump() {
        redisTemplate.opsForValue().increment(KEY);
    }
}
