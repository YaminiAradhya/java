import java.util.Arrays;
import java.util.List;

class Main10 {

    static List<String> resetShiftRoster(String[] roster,
                                         String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {"Manager", "Worker", "Supervisor"};

        List<String> list = resetShiftRoster(roster, "OPEN");

        System.out.println(list);

        list.set(1, "Worker");

        System.out.println(Arrays.toString(roster));

        try {
            list.add("Manager");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add elements");
        }
    }
}