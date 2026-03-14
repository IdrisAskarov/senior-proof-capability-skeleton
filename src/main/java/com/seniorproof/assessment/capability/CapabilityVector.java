package com.seniorproof.assessment.capability;

import java.util.EnumMap;
import java.util.Map;

public class CapabilityVector {
    private final Map<Capability, Integer> scores = new EnumMap<>(Capability.class);
    private int penalties;

    public void add(Capability capability, int score) { scores.merge(capability, score, Math::max); }
    public int get(Capability capability) { return scores.getOrDefault(capability, 0); }
    public Map<Capability, Integer> getScores() { return scores; }
    public int getPenalties() { return penalties; }
    public void addPenalty(int value) { this.penalties += value; }
}
