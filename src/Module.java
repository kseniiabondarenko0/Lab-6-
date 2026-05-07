import java.util.ArrayList;
import java.util.List;

public class Module {

    private String name;

    private int count;
    private List<CrewMember> crewList = new ArrayList<>();




    public Module(String name, int capacity) {
        if(capacity <= 0){throw new IllegalArgumentException("Capacity must be > 0");}
        this.name  = name;
        this.count = 0;
    }

    public boolean addCrewMember(CrewMember member) throws ModuleFullException {
        if (count >= crewList.size()) {
            throw new ModuleFullException("Module " + name + " is full.");
        }
        crewList.add(member);
        count++;

        System.out.println(member.getName() + " added to module " + name);
        return true;

    }





    public String getName() { return name; }

    public void showInfo() {
        System.out.println("Module: " + name + " | Count: " + count+ " | Occupancy: " + crewList.size());

        for (CrewMember crewMember : crewList) {
            System.out.println(crewMember.getName());
        }
    }

}