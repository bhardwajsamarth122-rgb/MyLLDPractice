package codingPlatform.scoring;

import codingPlatform.model.Submission;
import codingPlatform.model.Veridict;

public class DifficultScoringStrategy implements ScoringStrategy {
    @Override
    public int calculateScore(Submission submission) {
        return submission.getVeridict() == Veridict.ACCEPTED ?
                submission.getProblem().getPoints() : 0;
    }
}
