import java.time.LocalDate;

public class AccessCard {

    private String accessLevel;
    private LocalDate expirationDate;
    private String memberName;


    public AccessCard(String accessLevel, LocalDate expirationDate, String memberName) throws InvalidAccessCardDateException {
            if (expirationDate.isBefore(LocalDate.now())) {
                throw new InvalidAccessCardDateException("Access card has expired" +"Issue date " + expirationDate + " is in the past. Access cards must be issued today or later.)");
            }

            this.accessLevel = accessLevel;
            this.expirationDate = expirationDate;
            this.memberName = memberName;
    }


    public String getAccessLevel() {
        return accessLevel;
    }
    public LocalDate getExpirationDate() {
        return expirationDate;
    }
    public String getMemberName() {
        return memberName;
    }

    public void setAccessLevel(String accessLevel) {
        this.accessLevel = accessLevel;
    }
    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public void setExpirationDate(LocalDate expirationDate) throws InvalidAccessCardDateException {
        if (expirationDate.isBefore(LocalDate.now())) {
            throw new InvalidAccessCardDateException("Access card has expired" +"Issue date " + expirationDate + " is in the past. Access cards must be issued today or later.)");
        }
        this.expirationDate = expirationDate;
    }

    public String toString() {
        return "Access Card: " + memberName + " | Level: " + accessLevel + " | Expires: " + expirationDate;
    }
}
