package ffWork.domain.user;

public class IndividualUser extends User {
    private final String studentId;

    public IndividualUser(String email, String displayName, String studentId) {
        super(email, displayName);
        this.studentId = studentId;
    }

    @Override
    public String toString() {
        if (studentId == null || studentId.isBlank()) {
            return "Individual user: " + super.toString();
        }

        return super.toString() + " Student ID: " + studentId;
    }
}
