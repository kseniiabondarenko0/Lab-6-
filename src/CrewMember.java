import java.util.Comparator;
import java.util.UUID;

public class CrewMember {

    private String id;
    private String name;
    private int age;
    private Role role;
    private String specialization;
    private int missionHours;
    private String department;



    public CrewMember(String name, int age, Role role, String department) {
        if(age < 0){throw new IllegalArgumentException("Age cannot be negative");}
        this.id = UUID.randomUUID().toString();
        this.name= name;
        this.age = age;
        this.role =role ;
        this.department = department;
        this.missionHours = 0;
    }

    public CrewMember(String name, int age, Role role, String specialization, int missionHours) {
        if(age < 0){throw new IllegalArgumentException("Age cannot be negative");}
        if(missionHours < 0){throw new IllegalArgumentException("Mission hours cannot be negative");}
        //this.id = UUID.randomUUID().toString();
        this.name= name;
        this.age = age;
        this.role = role;
        this.specialization = specialization;
        this.missionHours  = missionHours;
    }
    //getters

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getMissionHours() {
        return missionHours;
    }

    public String getId(){
        return id;
    }

    public Role getRole() {
        return role;
    }

    public String getSpecialization() {
        return specialization;
    }
//0.1 Commander - print crew profile

    public void printProfile() {
        System.out.println("Hello! Meet " + name + ", a " + age + "-year-old " + role + "." + " This crew member specializes in " + specialization + " and has already completed " + missionHours + " mission hours.");
    }

    public void setAge(int age){
        if(age < 0){throw new IllegalArgumentException("Age cannot be negative");}
        this.age = age;
    }
    public void setMissionHours(int missionHours){
        if(missionHours < 0){throw new IllegalArgumentException("Mission hours cannot be negative");}
        this.missionHours = missionHours;
    }




    // 0.2 Quartermaster – oxygen allocation
    public void printOxygenAllocation(int distributionsPerDay) {
        int dailyUnits = (missionHours > 1000) ? 3 : 2;
        double perDistribution = (double) dailyUnits / distributionsPerDay;
        System.out.println(name + " needs " + dailyUnits + " oxygen units daily," + " which means " + perDistribution + " oxygen units per distribution.");
    }



    public void useSupply(Supply supply) throws InvalidSupplyException{
        if(!supply.isConsumable()){
            throw new InvalidSupplyException(getName()+ "Cannot consume " + supply.getName());
        }
        System.out.println(name + " used supply: " + supply.getName());
    }


    @Override
    public int compareTo( CrewMember other){
        return Integer.compare(this.age, other.age);
    }

    public static final Comparator<CrewMember> BY_ROLE_DESC_HOURS = Comparator.comparing(CrewMember::getRole).reversed().thenComparing(CrewMember::getMissionHours);




    @Override
    public String toString() {
        return "[" + id + "] " + name + " || " + role + " || " + specialization + " || Age: " + age + " || Hours: " + missionHours;
    }





}
