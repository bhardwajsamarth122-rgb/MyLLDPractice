package DesignPattern.singletonDesignPattern;

public class LazyInitialization {
    private LazyInitialization () {
    }
    private volatile static LazyInitialization lazyInitialization;
    public static LazyInitialization getLazyInitialization() {
        if(lazyInitialization == null) {
            synchronized(LazyInitialization.class) {
                if(lazyInitialization == null) {
                    lazyInitialization = new LazyInitialization();
                }
            }
        }
        return lazyInitialization;
    }
}
