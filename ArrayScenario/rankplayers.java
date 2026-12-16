
import java.util.*;

class rankplayers {

    static void rankPlayers(String[] players, int[] scores) {

        Integer[] indices = new Integer[players.length];

        for (int i = 0; i < indices.length; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, (a, b) -> {

            if (scores[a] != scores[b]) {
                return Integer.compare(scores[b], scores[a]);
            }

            return players[a].compareToIgnoreCase(players[b]);
        });

        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < indices.length; i++) {
            sortedPlayers[i] = players[indices[i]];
        }   

        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"John", "alex", "Bob", "ALex"};
        int[] scores = {90, 95, 90, 95};

        rankPlayers(players, scores);

        System.out.println(Arrays.toString(players));
    }
}
