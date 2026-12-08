package com.practice.java;

/** A page-hit counter that many request threads call at the same time. */
public class HitCounter {
    private int count;

    public void hit() {
        count++;
    }

    public int get() {
        return count;
    }
}
