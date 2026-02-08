package app;

import exceptions.WrongCommandException;

import java.io.IOException;
import java.io.ObjectInputStream;

public class GradesSchemeClass implements GradesScheme{

    /*
     * Serial Version UID of the Class
     */
    static final long serialVersionUID = 0L;

    /**
     * Version controller used to migrate older serialized objects
     * whenever structural changes are introduced.
     */
    private int version = 2;

    /** Subjects from all semesters and trimesters. */
    Subject[] c1semestre;
    Subject[] c1trimestre;
    Subject[] c2semestre;
    Subject[] c3semestre;
    Subject[] c2trimestre;
    Subject[] c4semestre;
    Subject[] c5semestre;
    Subject[] c3trimestre;
    Subject[] c6semestre;
    Subject[] allGrades;

    /**
     * Constructs a GradesSchemeClass and initializes all subject arrays.
     * Also populates the complete grading structure.
     */
    public GradesSchemeClass(){
        c1semestre = new Subject[4];
        c1trimestre = new Subject[1];
        c2semestre = new Subject[4];
        c3semestre = new Subject[4];
        c2trimestre = new Subject[1];
        c4semestre = new Subject[4];
        c5semestre = new Subject[4];
        c3trimestre = new Subject[1];
        c6semestre = new Subject[4];
        allGrades = new Subject[27];
        initialization();

    }

    /**
     * Initializes all subjects with their respective names and ECTS credits
     * and stores them in both semester-specific arrays and the global array.
     */
    private void initialization(){
        c1semestre[0] = new SubjectClass("AM1", 6);
        c1semestre[1] = new SubjectClass("ALGA", 6);
        c1semestre[2] = new SubjectClass("SL", 6);
        c1semestre[3] = new SubjectClass("IP", 9);
        allGrades[0] = c1semestre[0];
        allGrades[1] = c1semestre[1];
        allGrades[2] = c1semestre[2];
        allGrades[3] = c1semestre[3];

        c1trimestre[0] = new SubjectClass("CTCT", 3);
        allGrades[4] = c1trimestre[0];

        c2semestre[0] = new SubjectClass("AM2", 6);
        c2semestre[1] = new SubjectClass("MD", 6);
        c2semestre[2] = new SubjectClass("AC", 9);
        c2semestre[3] = new SubjectClass("POO", 9);
        allGrades[5] = c2semestre[0];
        allGrades[6] = c2semestre[1];
        allGrades[7] = c2semestre[2];
        allGrades[8] = c2semestre[3];

        c3semestre[0] = new SubjectClass("FISICA", 6);
        c3semestre[1] = new SubjectClass("LC", 6);
        c3semestre[2] = new SubjectClass("FSO", 9);
        c3semestre[3] = new SubjectClass("AED", 9);
        allGrades[9] = c3semestre[0];
        allGrades[10] = c3semestre[1];
        allGrades[11] = c3semestre[2];
        allGrades[12] = c3semestre[3];

        c2trimestre[0] = new SubjectClass("SSTD", 3);
        allGrades[13] = c2trimestre[0];

        c4semestre[0] = new SubjectClass("PE", 6);
        c4semestre[1] = new SubjectClass("TC", 6);
        c4semestre[2] = new SubjectClass("BD", 9);
        c4semestre[3] = new SubjectClass("LAP", 6);
        allGrades[14] = c4semestre[0];
        allGrades[15] = c4semestre[1];
        allGrades[16] = c4semestre[2];
        allGrades[17] = c4semestre[3];

        c5semestre[0] = new SubjectClass("CGI", 6);
        c5semestre[1] = new SubjectClass("IA", 6);
        c5semestre[2] = new SubjectClass("RC", 6);
        c5semestre[3] = new SubjectClass("ES", 9);
        allGrades[18] = c5semestre[0];
        allGrades[19] = c5semestre[1];
        allGrades[20] = c5semestre[2];
        allGrades[21] = c5semestre[3];

        c3trimestre[0] = new SubjectClass("PIIC/PIPP", 3);
        allGrades[22] = c3trimestre[0];

        c6semestre[0] = new SubjectClass("ADA", 6);
        c6semestre[1] = new SubjectClass("SD", 6);
        c6semestre[2] = new SubjectClass("ADC", 12);
        c6semestre[3] = new SubjectClass("Livre", 6);
        allGrades[23] = c6semestre[0];
        allGrades[24] = c6semestre[1];
        allGrades[25] = c6semestre[2];
        allGrades[26] = c6semestre[3];
    }


    public void changeGrade(int pos, int grade){
        allGrades[pos].setGrade(grade);
    }

    public Subject[] getSpecificGrades(int numberOfSemester) throws WrongCommandException{
        switch(numberOfSemester){
            case 1 -> { return c1semestre; }
            case 2 -> { return c1trimestre; }
            case 3 -> { return c2semestre; }
            case 4 -> { return c3semestre; }
            case 5 -> { return c2trimestre; }
            case 6 -> { return c4semestre; }
            case 7 -> { return c5semestre; }
            case 8 -> { return c3trimestre; }
            case 9 -> { return c6semestre; }
            default -> throw new WrongCommandException();
        }
    }


    public Subject[] getAllGrades(){
        return allGrades;
    }


    /**
     * Custom deserialization method.
     * Restores the object state and applies migration logic when needed
     * to maintain compatibility with older serialized versions.
     *
     * @param in object input stream used for deserialization
     * @throws IOException if an I/O error occurs
     * @throws ClassNotFoundException if the class cannot be found
     * @pre in != null
     */
    private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        migrateIfNeeded();
    }

    /**
     * Checks whether the serialized object requires migration
     * and applies the necessary updates to match the current version.
     */
    private void migrateIfNeeded() {
        if (version < 2) {
            fixAC();
            version = 2;
        }
    }

    /**
     * Fixes outdated ECTS values for the subject "AC".
     * Ensures that the subject has the correct number of credits.
     * (Reason for version 2 of grades scheme class).
     */
    private void fixAC() {
        for (Subject s : allGrades) {
            if (s.getName().equals("AC") && s.getEcts() == 6)
                s.setEcts(9);
        }
    }


}
