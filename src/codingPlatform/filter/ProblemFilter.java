package codingPlatform.filter;

import codingPlatform.model.Difficulty;
import codingPlatform.model.Problem;

import java.util.List;
import java.util.stream.Collectors;

public class ProblemFilter {
    public static List<Problem> filter (
        List<Problem> problems,
        Difficulty difficulty,
        String category
    ) {
        return problems.stream()
                .filter(problem -> difficulty == null ||
                        problem.getDifficulty() == difficulty)
                .filter(problem -> category == null ||
                        problem.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

}
