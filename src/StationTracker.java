public class StationTracker {

    public static void main(String[] args) {

        // 0.3 Station Tracker – array of 10 crew members
        CrewMember[] crew = new CrewMember[10];

        crew[0] = new CrewMember("Mike", 34, Role.COMMANDER, "Tactical Operations", 1350);
        crew[1] = new CrewMember("Lahcen",   28, Role.PILOT,     "2nd Pilot",          480);
        crew[2] = new CrewMember("Ania",    41, Role.COOK,  "Life Support",         1400);
        crew[3] = new CrewMember("Sofia",   30, Role.ENGINEER, "Astrobiology",           780);
        crew[4] = new CrewMember("Kate", 37, Role.DOCTOR,     "Emergency Medicine",    950);
        crew[5] = new CrewMember("Donald",   25, Role.PILOT,     "Navigation",             300);
        crew[6] = new CrewMember("Viktoria",   45, Role.ENGINEER,  "Robotics&Machines",              1750);
        crew[7] = new CrewMember("David",  32, Role.ENGINEER, "Quantum Physics",        520);
        crew[8] = new CrewMember("Marcus",   39, Role.DOCTOR,     "Neurology",             200);
        crew[9] = new CrewMember("Hania",    27, Role.COMMANDER, "Strategic Planning",     500);

        // Print each crew member's profile and oxygen allocation
        for (int i = 0; i < crew.length; i++) {
            crew[i].printProfile();
            crew[i].printOxygenAllocation(2);
            System.out.println();
        }

        // Compute and print averages
        double totalAge = 0, totalHours = 0;
        for (int i = 0; i < crew.length; i++) {
            totalAge   += crew[i].getAge();
            totalHours += crew[i].getMissionHours();
        }

        System.out.println("Average age: " + totalAge / crew.length);
        System.out.println("Average mission hours: " + totalHours / crew.length);
    }
}
