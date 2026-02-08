package app;

import java.util.Iterator;
import java.io.Serializable;
public interface Subject extends Serializable{

    /**
     * Returns the subject name.
     * @return subject name
     */
    String getName();

    /**
     * Returns the current subject grade.
     * @return subject grade
     */
    double getGrade();

    /**
     * Returns the number of ECTS credits of the subject.
     * @return ECTS credits
     */
    int getEcts();

    /**
     * Updates the subject grade.
     * @param grade new grade to assign
     * @pre grade >= 0
     */
    void setGrade(double grade);

    /**
     * Creates and returns a deep copy of this subject.
     * The new instance will contain the same name, grade, and ECTS credits.
     * @return a copy of the current Subject
     */
    Subject copy();

    /**
     * Updates the number of ECTS credits assigned to the subject.
     * (Especial case for un update on the grade scheme)
     * @param ects new number of ECTS credits
     * @pre ects > 0
     */
    void setEcts(int ects);

}
