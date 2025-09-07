package helpdesk;
public class Category {
    private int id;
    private String name;
    private int slaHours;
    private String escalationRules;

    public Category(int id, String name, int slaHours, String escalationRules) {
        this.id = id;
        this.name = name;
        this.slaHours = slaHours;
        this.escalationRules = escalationRules;
    }

    public String getName() { return name; }
    public int getSlaHours() { return slaHours; }
}
