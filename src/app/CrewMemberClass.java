package app;
import java.util.Iterator;
import java.util.List;

public class CrewMemberClass implements CrewMember{

    /*
     * Serial Version UID of the Class
     */
    static final long serialVersionUID = 0L;

    /*
     * Crew Member's name
     */
    String name;

    /*
     * Crew Member's grade scheme
     */
    GradesScheme gs;

    /**
     * Initializes the object (crew member) with it´s name and grade scheme
     * @param name subject name
     * @param gs subject grade scheme
     * @pre name != null && gs != null
     */
    public CrewMemberClass(String name, GradesScheme gs) {
        this.name = name;
        this.gs = gs;
    }

    public String getName() {
        return name;
    }

    public GradesScheme getGradesScheme() {
        return gs;
    }


}
