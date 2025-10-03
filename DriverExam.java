import java.util.Arrays;

// driver exam grading (15 Qs, A-D, pass >=10)
public class DriverExam {
    // ans key
    private static final char[] DEFAULT_KEY = {
        'B','D','A','A','C','A','B','A','C','D','B','C','D','A','D'
    };

    private final char[] correct;   // key
    private final char[] student;   // user ans
    public static final int PASSING_SCORE = 10; // pass >=10

    // ctor: copy key + student ans
    public DriverExam(char[] studentAnswers) {
        if (studentAnswers == null || studentAnswers.length != DEFAULT_KEY.length) {
            throw new IllegalArgumentException("len must be " + DEFAULT_KEY.length);
        }
        this.correct = Arrays.copyOf(DEFAULT_KEY, DEFAULT_KEY.length);
        this.student = new char[studentAnswers.length];
        for (int i = 0; i < studentAnswers.length; i++) {
            char c = Character.toUpperCase(studentAnswers[i]); // norm to upper
            this.student[i] = c;
        }
    }

    // check valid A-D
    public static boolean isValid(char c) {
        return c == 'A' || c == 'B' || c == 'C' || c == 'D';
    }

    // pass?
    public boolean passed() {
        return totalCorrect() >= PASSING_SCORE;
    }

    // # correct
    public int totalCorrect() {
        int count = 0;
        for (int i = 0; i < correct.length; i++) {
            if (student[i] == correct[i]) count++;
        }
        return count;
    }

    // # wrong
    public int totalIncorrect() {
        return correct.length - totalCorrect();
    }

    // list missed Qs (1-based)
    public int[] questionsMissed() {
        int[] tmp = new int[correct.length];
        int idx = 0;
        for (int i = 0; i < correct.length; i++) {
            if (student[i] != correct[i]) {
                tmp[idx++] = i + 1; // store Q#
            }
        }
        return Arrays.copyOf(tmp, idx);
    }

    // % score
    public double yourScore() {
        return (totalCorrect() * 100.0) / correct.length;
    }

    // get key (copy)
    public char[] getAnswerKey() {
        return Arrays.copyOf(correct, correct.length);
    }

    // get student ans (copy)
    public char[] getStudentAnswers() {
        return Arrays.copyOf(student, student.length);
    }
}
