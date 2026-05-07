import java.util.ArrayList;
import java.util.List;

public class SpaceStation {

    private List<Officer> officers;
    private CrewMember[] crew;
    private int crewCount;
    private List<Supply> supplies;
    private Module[][] stationMap;

    public SpaceStation(int crewCapacity, int mapRows, int mapCols) {
        this.officers  = new ArrayList<>();
        this.crew  = new CrewMember[crewCapacity];
        this.crewCount= 0;
        this.supplies= new ArrayList<>();
        this.stationMap = new Module[mapRows][mapCols];
    }


    public boolean addCrewMember(CrewMember member) {
        if (crewCount >= crew.length) {
            System.out.println("Station crew capacity reached.");
            return false;
        }
        crew[crewCount++] = member;
        return true;
    }

    public boolean removeCrewMember(String id) {
        for (int i = 0; i < crewCount; i++) {
            if (crew[i].getId().equals(id)) {
                crew[i] = crew[--crewCount];
                crew[crewCount] = null;
                return true;
            }
        }
        System.out.println("Crew member with id " + id + " not found.");
        return false;
    }


    public void addOfficer(Officer officer) {
        officers.add(officer);
    }

    public boolean removeOfficer(String id) {
        return officers.removeIf(o -> o.getId().equals(id));
    }

    public void addSupply(Supply supply) {
        supplies.add(supply);
    }


    public void setModule(int row, int col, Module module) {
        stationMap[row][col] = module;
    }

    public Module getModule(int row, int col) {
        return stationMap[row][col];
    }


    public void printStatus() {
        System.out.println("Space Station Status");

        System.out.print("Officers");
        for (Officer o : officers)
            System.out.println("  " + o);

        System.out.print("Crew Members");
        for (int i = 0; i < crewCount; i++)
            System.out.println("  " + crew[i]);

        System.out.print(" Supplies");
        for (Supply s : supplies)
            System.out.println("  " + s);

        System.out.print("Station Map");
        for (int r = 0; r < stationMap.length; r++) {
            for (int c = 0; c < stationMap[r].length; c++) {
                Module m = stationMap[r][c];
                String cell = (m != null) ? m.getName() : "empty";
                System.out.print("  [" + cell + "]");
            }
            System.out.println();
        }
    }
}