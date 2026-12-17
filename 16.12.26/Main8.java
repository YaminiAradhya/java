import java.util.Arrays;

class Event {

    int id;

    Event(int id) {
        this.id = id;
    }
}

class Main8 {

    static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("Capacity is too small");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] events = {
            new Event(101),
            new Event(102),
            new Event(103)
        };

        Event[] newEvents = growQueue(events, 5);

        for (Event e : newEvents) {

            if (e != null) {
                System.out.println(e.id);
            } else {
                System.out.println("null");
            }
        }
    }
}