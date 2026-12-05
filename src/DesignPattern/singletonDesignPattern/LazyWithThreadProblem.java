package DesignPattern.singletonDesignPattern;

public class LazyWithThreadProblem {
    private LazyWithThreadProblem () {
    }
    private static LazyWithThreadProblem lazyWithThreadProblem;
    public static LazyWithThreadProblem getLazyWithThreadProblem() {
        if(lazyWithThreadProblem == null) {
            lazyWithThreadProblem = new LazyWithThreadProblem();
        }
        return lazyWithThreadProblem;
    }
}
