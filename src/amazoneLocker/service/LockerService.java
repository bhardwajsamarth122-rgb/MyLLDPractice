package amazoneLocker.service;

import amazoneLocker.Entity.Locker;
import amazoneLocker.Entity.LockerAssignment;
import amazoneLocker.Entity.LockerStation;
import amazoneLocker.Entity.Package;
import amazoneLocker.enums.AssignmentStatus;
import amazoneLocker.helper.PickUpCodeGenerator;
import amazoneLocker.strategy.LockerSelectionStrategy;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class LockerService {
    private final LockerStation station;
    private final LockerSelectionStrategy strategy;
    private final PickUpCodeGenerator codeGenerator;

    private final Map<String, LockerAssignment> assignmentById;
    private final Map<String, LockerAssignment> assignmentByCode;

    private final Supplier<Instant> timeProvider;

    public LockerService(LockerStation station, LockerSelectionStrategy strategy) {
        this(station, strategy, Instant::now);
    }

    public LockerService(LockerStation station, LockerSelectionStrategy strategy,
                         Supplier<Instant> timeProvider) {
        this.station = station;
        this.strategy = strategy;
        this.timeProvider = timeProvider;
        this.codeGenerator = new PickUpCodeGenerator();
        this.assignmentByCode = new HashMap<>();
        this.assignmentById = new HashMap<>();
    }

    public synchronized LockerAssignment depositPackage(Package pkg) {

        for(LockerAssignment assignment : assignmentById.values()) {
            if(assignment.getPackage().getPackageId().equals(pkg.getPackageId()) &&
                    (assignment.getStatus() == AssignmentStatus.ACTIVE ||
                    assignment.getStatus() == AssignmentStatus.EXPIRED)) {
                throw new IllegalStateException("Package is already assigned");
            }
        }

        Locker locker= strategy.selectLocker(station.getLockers(), pkg);

        if(locker == null) {
            throw new IllegalStateException("No suitable locker available");
        }

        String code = codeGenerator.generateCode(assignmentByCode.keySet());
        String assignmentId = "A" + (assignmentById.size() + 1);

        LockerAssignment assignment = new LockerAssignment(
          assignmentId, pkg, locker, code, timeProvider.get()
        );

        locker.occupy();

        assignmentById.put(assignmentId, assignment);
        assignmentByCode.put(code, assignment);

        return assignment;

    }

    

}
