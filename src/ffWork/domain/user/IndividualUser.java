package ffWork.domain.user;

public class IndividualUser extends User {
    private String studentId;

    public IndividualUser(String email, String displayName, String studentId) {
        super(email, displayName);
        this.studentId = studentId;
    }

    public IndividualUser(String email, String displayName) {
        super(email, displayName);
    }

    @Override
    public String toString() {
        if (studentId == null || studentId.isBlank()) {
            return "Individual user: " + super.toString();
        }

        return super.toString() + " Student ID: " + studentId;
    }
}
