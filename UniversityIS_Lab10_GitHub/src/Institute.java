import java.util.ArrayList;
import java.util.List;

public class Institute {
    private final String name;
    private final String address;
    private final List<ResearchAssociate> researchers = new ArrayList<>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public List<ResearchAssociate> getResearchers() { return java.util.Collections.unmodifiableList(new ArrayList<>(researchers)); }

    public void addResearcher(ResearchAssociate researcher) {
        if (researchers.contains(researcher)) throw new IllegalArgumentException("Сотрудник уже на кафедре.");
        researchers.add(researcher);
    }
}
