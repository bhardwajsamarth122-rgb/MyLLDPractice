package amazoneLocker.strategy;

import amazoneLocker.Entity.Locker;
import amazoneLocker.Entity.Package;

import java.util.List;

public interface LockerSelectionStrategy {
    Locker selectLocker(List<Locker> lockers, Package pkg);
}
