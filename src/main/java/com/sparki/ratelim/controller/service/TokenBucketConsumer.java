package com.sparki.ratelim.controller.service;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@AllArgsConstructor
@NoArgsConstructor
public class TokenBucketConsumer {

    private Map<String, Bucket> tokenBuckets;

    public boolean tryConsume(String token) {
        /*
        1. нужно создать/взять существующий бакет/токен
        2. проверить сколько токенов осталось
        3. в случае если есть свободные - разрешить вызов
        иначе не разрешать вызов

         */
        Bucket bucket = tokenBuckets.getOrDefault(token, new Bucket(10, 1));

        if (bucket.getThreshold() <= bucket.getCurrent()) {
            return false;
        }


        return true;
    }
}
