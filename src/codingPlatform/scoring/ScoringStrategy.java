package codingPlatform.scoring;

import codingPlatform.model.Submission;

public interface ScoringStrategy {
    int calculateScore(Submission submission);
}
