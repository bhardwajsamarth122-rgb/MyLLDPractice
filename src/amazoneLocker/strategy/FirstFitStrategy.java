package amazoneLocker.strategy;

import amazoneLocker.Entity.Locker;
import amazoneLocker.Entity.Package;

import java.util.List;

public class FirstFitStrategy implements LockerSelectionStrategy{
    @Override
    public Locker selectLocker(List<Locker> lockers, Package pkg) {
        for(Locker locker : lockers) {
            if(locker.canFit(pkg)) {
                return locker;
            }
        }
        return null;
    }
}
