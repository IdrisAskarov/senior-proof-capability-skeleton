package com.seniorproof.assessment.rules;

import com.seniorproof.assessment.capability.Capability;

public record ScoreRule(RuleCondition condition, Capability capability, int score) {}
