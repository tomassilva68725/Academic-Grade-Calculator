package app;

import exceptions.WrongCommandException;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

public interface AppManager extends Serializable {

    /**
     * Returns the currently authenticated user.
     * @return current CrewMember, or null if no user is logged in
     */
    CrewMember getUser();

    /**
     * Changes the active user based on the provided name.
     * If the name is null, the current user is cleared.
     *
     * @param name name of the user to authenticate
     * @pre name == null || crew.containsKey(name.toLowerCase())
     */
    void changeUser(String name);

    /**
     * Checks whether a crew member exists in the system.
     *
     * @param name name of the crew member
     * @return true if the crew member exists, false otherwise
     * @pre name != null
     */
    boolean hasCrewMember(String name);

    /**
     * Retrieves a crew member by name.
     *
     * @param name name of the crew member
     * @return the corresponding CrewMember, or null if not found
     * @pre name != null
     */
    CrewMember getCrewMember(String name);

    /**
     * Returns an iterator over all registered crew members.
     * @return iterator containing all CrewMemberClass instances
     */
    public Iterator<CrewMemberClass> getAllCrewMembers();

    /**
     * Returns a list containing the names of all registered crew members.
     * @return ArrayList with every crew member name
     */
    List getAllCrewMembersNames();

    /**
     * Creates and registers a new crew member with an empty grading scheme.
     *
     * @param name name of the new crew member
     * @pre name != null && !name.isBlank()
     * @pre !crew.containsKey(name.toLowerCase().trim())
     */
    void addNewCrewMember(String name);

    /**
     * Removes a crew member from the system.
     *
     * @param name name of the crew member to remove
     * @pre name != null
     */
    public void deleteCrewMember(String name);

    /**
     * Retrieves all subjects associated with the current user.
     *
     * @return array containing all subjects
     * @pre user != null
     */
    Subject[] getAllGrades();

    /**
     * Returns a deep copy of all subjects associated with the current user.
     * Intended for simulation purposes to prevent modification
     * of the original data.
     *
     * @return copied array of subjects
     * @pre user != null
     */
    Subject[] getAllGradesToTest();

    /**
     * Retrieves the subjects for a specific semester or trimester.
     *
     * @param numberOfSemester identifier of the academic period
     * @return array of subjects corresponding to the requested period
     * @throws WrongCommandException if the identifier is invalid
     * @pre user != null
     * @pre 1 <= numberOfSemester <= 9
     */
    Subject[] getSpecificGrades(int numberOfSemester) throws WrongCommandException;

    /**
     * Returns a deep copy of the subjects from a specific semester.
     * Used for grade simulations without affecting real data.
     *
     * @param numberOfSemester identifier of the academic period
     * @return copied array of subjects
     * @throws WrongCommandException if the identifier is invalid
     * @pre user != null
     */
    Subject[] getSpecificGradesToTest(int numberOfSemester) throws WrongCommandException;

    /**
     * Calculates the index limit in the global subjects array
     * corresponding to the selected semester.
     * Useful for determining ranges when computing averages.
     *
     * @param choice semester identifier
     * @return index representing the upper bound (exclusive)
     * @throws WrongCommandException if the identifier is invalid
     * @pre 1 <= choice <= 9
     */
    int indexTillSemesterCalculator(int choice) throws WrongCommandException;
}

