package test;

import ffWork.domain.user.CompanyUser;
import ffWork.domain.user.IndividualUser;
import ffWork.domain.user.User;

public class UserTest {
    public static void main(String[] args) {
        User janKowalski = new User("jankowalski@email.com", "Jan Kowalski");
        System.out.println(janKowalski);


        IndividualUser individualUser = new IndividualUser("jankowalski@email.com",
                "Jan Kowalski", "123");
        System.out.println(individualUser);


        CompanyUser companyUser = new CompanyUser(
                "firma@firma.pl",
                "display name",
                "company name",
                "1234567689"
        );
        System.out.println(companyUser);
    }
}
