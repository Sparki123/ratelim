package com.sparki.ratelim.controller.service;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Bucket {
    private long threshold;
    private long capacity;
    private long current;

    public Bucket(long threshold, long current) {
        this.threshold = threshold;
        this.current = current;
    }
}