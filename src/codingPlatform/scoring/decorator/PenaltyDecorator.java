package codingPlatform.scoring.decorator;

import codingPlatform.model.Submission;
import codingPlatform.model.Veridict;
import codingPlatform.scoring.ScoringStrategy;

public class PenaltyDecorator extends ScoringDecorator{
    public PenaltyDecorator(ScoringStrategy wrappedStrategy) {
        super(wrappedStrategy);
    }

    @Override
    public int calculateScore(Submission submission) {
        int score = wrappedStrategy.calculateScore(submission);

        if(submission.getVeridict() == Veridict.ACCEPTED) {
            int penalty = submission.getPreviousFailedAttempts() * 10;
            if(penalty > 0) {
                System.out.println("Failed attempt penalty : -" +penalty);
            }
            score -= penalty;
        }

        return score;
    }
}
