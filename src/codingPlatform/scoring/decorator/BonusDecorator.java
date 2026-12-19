package codingPlatform.scoring.decorator;

import codingPlatform.model.Submission;
import codingPlatform.model.Veridict;
import codingPlatform.scoring.ScoringStrategy;

public class BonusDecorator extends ScoringDecorator {

    public BonusDecorator(ScoringStrategy scoringStrategy) {
        super(scoringStrategy);
    }
    @Override
    public int calculateScore(Submission submission) {
        int score = wrappedStrategy.calculateScore(submission);

        if(submission.getVeridict() == Veridict.ACCEPTED
            && submission.getPreviousFailedAttempts() == 0) {
            score += 50;
            System.out.println("First attempt bonus : +50");
        }

        return score;
    }
}
