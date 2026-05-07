import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class SpaceStationTester {

    public static void main(String[] args) {

        System.out.println("Crew Members:");
        List<CrewMember> crew = new ArrayList<>();

        crew.add(new Engineer ("Mia",     43, "Engineering", "Electrical Systems", 2100));
        crew.add(new Scientist("Maria",   34, "Research",    "Astrobiology",       1500));
        crew.add(new Pilot    ("Kseniia", 29, "Flight",      3465,                 3000));
        crew.add(new Medic    ("Samuel",  38, "Medical",     "Emergency Care",     1800));
        crew.add(new Engineer ("Leo",     27, "Engineering", "Propulsion",          900));
        crew.add(new Scientist("Nadia",   31, "Research",    "Astrophysics",       2200));
        crew.add(new Pilot    ("Oleg",    45, "Flight",      5000,                 4100));

        crew.add(new Engineer("Mia", 43, Role.ENGINEER, "Electrical Systems", 2100));
    }
}