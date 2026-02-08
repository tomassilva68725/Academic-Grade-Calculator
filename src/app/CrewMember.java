package app;
import java.io.Serializable;
public interface CrewMember extends Serializable{

    /**
     * Returns the subject name.
     * @return subject name
     */
    String getName();

    /**
     * Returns the subject Grades Scheme.
     * @return subject GradesScheme
     */
    GradesScheme getGradesScheme();

}
