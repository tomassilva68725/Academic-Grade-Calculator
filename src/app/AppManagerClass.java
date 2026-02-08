package app;

import exceptions.*;

import java.awt.*;
import java.io.Serial;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class AppManagerClass implements AppManager {

    /*
     * Serial Version UID of the Class
     */
    @Serial
    static final long serialVersionUID = 0L;

    /**
     * Currently authenticated user.
     */
    private CrewMember user;

    /**
     * Map containing all registered crew members,
     * indexed by their normalized name.
     */
    HashMap<String, CrewMemberClass> crew = new HashMap<>();

    /**
     * Constructs an AppManagerClass instance.
     * Initializes the application manager with no active user.
     */
    public AppManagerClass() {

    }

    public CrewMember getUser() {
        return user;
    }

    public void changeUser(String name) {
        if(name == null)
            user = null;
        else
            user = crew.get(name.toLowerCase());
    }

    public boolean hasCrewMember(String name){
        return crew.containsKey(name.toLowerCase().trim());
    }

    public CrewMember getCrewMember(String name){
        return crew.get(name);
    }

    public Iterator<CrewMemberClass> getAllCrewMembers(){
        return crew.values().iterator();
    }

    public ArrayList<String> getAllCrewMembersNames(){
        Iterator<CrewMemberClass> it =crew.values().iterator();
        ArrayList<String> names = new ArrayList<>();
        while(it.hasNext()){
            CrewMember c = it.next();
            names.add(c.getName());
        }
        return names;}

    public void addNewCrewMember(String name){
        GradesScheme gs = new GradesSchemeClass();
        CrewMemberClass member  = new CrewMemberClass(name, gs);
        crew.put(name.toLowerCase().trim(), member);
    }

    public void deleteCrewMember(String name) {
        crew.remove(name.toLowerCase().trim());
    }

    public Subject[] getAllGrades(){
        return user.getGradesScheme().getAllGrades();
    }

    public Subject[] getAllGradesToTest() {
        Subject[] real = getAllGrades();
        Subject[] copy = new Subject[real.length];
        for (int i = 0; i < real.length; i++) {
            SubjectClass s = (SubjectClass) real[i];
            copy[i] = s.copy();
        }
        return copy;
    }


    public Subject[] getSpecificGrades(int numberOfSemester) throws WrongCommandException {
        return user.getGradesScheme().getSpecificGrades(numberOfSemester);
    }

    public Subject[] getSpecificGradesToTest(int numberOfSemester) throws WrongCommandException {
        Subject[] real = getSpecificGrades(numberOfSemester);
        Subject[] copy = new Subject[real.length];
        for (int i = 0; i < real.length; i++) {
            SubjectClass s = (SubjectClass) real[i];
            copy[i] = s.copy();
        }
        return copy;
    }

    public int indexTillSemesterCalculator(int choice) throws WrongCommandException{
        return switch (choice) {
            case 1 -> 4;
            case 2 -> 5;
            case 3 -> 9;
            case 4 -> 13;
            case 5 -> 14;
            case 6 -> 18;
            case 7 -> 22;
            case 8 -> 23;
            case 9 -> 27;
            default -> throw new WrongCommandException();
        };
    }

}