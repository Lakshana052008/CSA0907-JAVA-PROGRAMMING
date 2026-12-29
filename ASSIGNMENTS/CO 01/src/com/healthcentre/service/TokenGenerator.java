package com.healthcentre.service;
/** One instance per branch, so two branches never share a sequence. */
public class TokenGenerator {
    private int last;
    public TokenGenerator() { this(0); }
    public TokenGenerator(int lastIssued) { this.last = lastIssued; }
    public synchronized int next() {
        last = Math.addExact(last, 1);      // throws instead of silently overflowing
        return last;
    }
}
