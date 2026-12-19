package codingPlatform.scoring.decorator;

import codingPlatform.scoring.ScoringStrategy;

public abstract class ScoringDecorator implements ScoringStrategy {

    protected final ScoringStrategy wrappedStrategy;

    public ScoringDecorator(ScoringStrategy wrappedStrategy) {
        this.wrappedStrategy = wrappedStrategy;
    }
}
