import java.util.Arrays;
import java.util.Comparator;

class Main2 {

    static void rankPlayers(String[] players, int[] scores) {

        Integer[] index = new Integer[players.length];

        for (int i = 0; i < index.length; i++) {
            index[i] = i;
        }

        Arrays.sort(index, (a, b) -> {

            if (scores[a] != scores[b]) {
                return Integer.compare(scores[b], scores[a]);
            }

            return players[a].compareToIgnoreCase(players[b]);
        });

        String[] result = new String[players.length];

        for (int i = 0; i < index.length; i++) {
            result[i] = players[index[i]];
        }

        System.arraycopy(result, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"John", "alice", "Bob", "David"};

        int[] scores = {80, 95, 80, 90};

        rankPlayers(players, scores);

        System.out.println(Arrays.toString(players));
    }
}