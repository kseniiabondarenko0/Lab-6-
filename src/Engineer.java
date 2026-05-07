public class Engineer extends CrewMember {
    public Engineer(String name, int age, String department, String specialization, int missionHours) {
        super(name, age, Role.ENGINEER, specialization, missionHours); // role hardcoded here
    }
}