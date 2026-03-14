package com.seniorproof.assessment.scoring;

import com.seniorproof.assessment.capability.Capability;
import com.seniorproof.assessment.capability.CapabilityVector;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionCapabilityAggregator {
    public CapabilityVector aggregate(List<CapabilityVector> vectors) {
        CapabilityVector aggregated = new CapabilityVector();
        if (vectors == null) return aggregated;
        for (CapabilityVector vector : vectors) {
            for (Capability capability : Capability.values()) {
                aggregated.add(capability, vector.get(capability));
            }
            aggregated.addPenalty(vector.getPenalties());
        }
        return aggregated;
    }
}
