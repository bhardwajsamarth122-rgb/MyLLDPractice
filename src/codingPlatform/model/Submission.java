package codingPlatform.model;

public class Submission {
    private final Participant participant;
    private final Problem problem;
    private final Veridict veridict;
    private final int previousFailedAttempts;


    public Submission(Participant participant, Problem problem, Veridict veridict, int previousFailedAttempts) {
        this.participant = participant;
        this.problem = problem;
        this.veridict = veridict;
        this.previousFailedAttempts = previousFailedAttempts;
    }

    public Participant getParticipant() {
        return participant;
    }

    public Problem getProblem() {
        return problem;
    }

    public Veridict getVeridict() {
        return veridict;
    }

    public int getPreviousFailedAttempts() {
        return previousFailedAttempts;
    }
}
