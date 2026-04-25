package ffWork.domain.user;

public class CompanyUser extends User {
    private final String companyName;
    private final String taxId;

    public CompanyUser(String email, String displayName, String companyName, String taxId) {
        super(email, displayName);

        if (companyName == null || companyName.isBlank()) {
            throw new IllegalArgumentException("Company name cannot be empty");
        }

        if (taxId == null || taxId.isBlank()) {
            throw new IllegalArgumentException("Tax ID cannot be empty");
        }

        this.companyName = companyName;
        this.taxId = taxId;
    }

    @Override
    public String toString() {
        return super.toString() + " Company name: " + companyName + " Tax ID: " + taxId;
    }
}
