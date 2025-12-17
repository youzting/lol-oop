import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Team <T extends Champion> {
    private String name;
    private Map<String, T> team = new HashMap<>();

    public Team(String name) {
        this.name = name;
    }

    public void addChampion(T champion) {
        team.put(champion.getName(), champion);
    }
    public T getChampion(String name) {
        return team.get(name);
    }
    public boolean exists(String name) {
        return team.containsKey(name);
    }

    public List<T> getMembers() {
        return new ArrayList<>(team.values());
    }
    public String getName() {
        return name;
    }
}
