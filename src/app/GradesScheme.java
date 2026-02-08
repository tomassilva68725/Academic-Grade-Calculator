package app;

import exceptions.WrongCommandException;
import java.io.Serializable;
public interface GradesScheme extends Serializable{

    /**
     * Updates the grade of a subject located at the specified position
     * in the global subjects array.
     *
     * @param pos index of the subject in the array
     * @param grade new grade to assign
     * @pre 0 <= pos < allGrades.length
     * @pre 0 <= grade <= 20
     */
    void changeGrade(int pos, int grade);

    /**
     * Returns the subjects associated with a specific semester or trimester.
     *
     * @param numberOfSemester identifier of the academic period
     * @return array of subjects corresponding to the requested period
     * @throws WrongCommandException if the provided identifier is invalid
     * @pre 1 <= numberOfSemester <= 9
     */
    Subject[] getSpecificGrades(int numberOfSemester) throws WrongCommandException;

    /**
     * Returns the array containing all subjects in the grading scheme.
     * @return array with every subject
     */
    Subject[] getAllGrades();

}
