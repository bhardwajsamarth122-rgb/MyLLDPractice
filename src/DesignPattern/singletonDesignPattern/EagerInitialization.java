package DesignPattern.singletonDesignPattern;

public class EagerInitialization {
    private EagerInitialization () {
    }
    private final static EagerInitialization eagerInitialization = new EagerInitialization();
    public static EagerInitialization getEagerInitializationObject() {
        return eagerInitialization;
    }
}
