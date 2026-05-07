import java.util.UUID;

public class Officer {

    private String id;
    private String name;
    private String rank;
    private String department;
    private String specialization;
    private int yearsOfExperience;

    public Officer(String name, String rank, String department, String specialization, int yearsOfExperience) {
        if(yearsOfExperience < 0){throw new IllegalArgumentException("Years of experience cannot be negative");}
        this.id                = UUID.randomUUID().toString();
        this.name              = name;
        this.rank              = rank;
        this.department        = department;
        this.specialization    = specialization;
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getId()   { return id; }
    public String getName() { return name; }


    public void setNames(String name) { this.name = name; }
    public void setRank(String rank) { this.rank = rank; }

    public void setYearsOfExperience(int yearsOfExperience) {
        if(yearsOfExperience < 0){throw new IllegalArgumentException("Years of experience cannot be negative");}
        this.yearsOfExperience = yearsOfExperience;
    }


    @Override
    public String toString() {
        return "[" + id + "] " + name + " | Rank: " + rank
                + " | Dept: " + department + " | Spec: " + specialization
                + " | Experience: " + yearsOfExperience + " years";
    }
}