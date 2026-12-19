package codingPlatform.scoring;

import codingPlatform.model.Submission;
import codingPlatform.model.Veridict;

public class FixedScoringStrategy implements ScoringStrategy {
    @Override
    public int calculateScore(Submission submission) {
        return submission.getVeridict() == Veridict.ACCEPTED ? 100 : 0;
    }
}
