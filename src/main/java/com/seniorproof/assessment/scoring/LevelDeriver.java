package com.seniorproof.assessment.scoring;

import com.seniorproof.assessment.capability.Capability;
import com.seniorproof.assessment.capability.CapabilityVector;
import com.seniorproof.assessment.model.EngineerLevel;
import org.springframework.stereotype.Service;

@Service
public class LevelDeriver {
    public EngineerLevel derive(CapabilityVector vector) {
        int architecture = adjusted(vector, Capability.ARCHITECTURE_THINKING);
        int distributed = adjusted(vector, Capability.DISTRIBUTED_SYSTEM_AWARENESS);
        int debugging = adjusted(vector, Capability.DEBUGGING_REASONING);
        int mechanism = adjusted(vector, Capability.MECHANISM_EXPLANATION);
        int tradeoff = adjusted(vector, Capability.TRADEOFF_ANALYSIS);
        int concurrency = adjusted(vector, Capability.CONCURRENCY_UNDERSTANDING);

        if (architecture >= 3 && distributed >= 3 && debugging >= 3) return EngineerLevel.STAFF;
        if (debugging >= 3 && mechanism >= 3 && tradeoff >= 2) return EngineerLevel.SENIOR;
        if (concurrency >= 2 || debugging >= 2) return EngineerLevel.MIDDLE;
        return EngineerLevel.JUNIOR;
    }

    private int adjusted(CapabilityVector vector, Capability capability) {
        return Math.max(0, vector.get(capability) - vector.getPenalties());
    }
}
