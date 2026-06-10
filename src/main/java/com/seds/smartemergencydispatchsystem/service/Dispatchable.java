package com.seds.smartemergencydispatchsystem.service;

import com.seds.smartemergencydispatchsystem.entity.DispatchLog;
import com.seds.smartemergencydispatchsystem.entity.EmergencyRequest;

/**
 * OOP Pillar: ABSTRACTION + POLYMORPHISM
 *
 * Interface defining the contract for any dispatch strategy.
 * Different implementations can provide different dispatch algorithms
 * (e.g. nearest-first, priority-based) — this is POLYMORPHISM via interfaces.
 */
public interface Dispatchable {

    /**
     * Dispatch the most suitable unit for the given emergency.
     */
    DispatchLog dispatch(EmergencyRequest request);

    /**
     * Resolve and close a dispatched emergency.
     */
    DispatchLog resolve(Long dispatchLogId, String outcome);
}