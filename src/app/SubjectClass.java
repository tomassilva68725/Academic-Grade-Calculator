package app;

public class SubjectClass implements Subject{

    /*
     * Serial Version UID of the Class
     */
    static final long serialVersionUID = 0L;

    /**
     * Name of the subject.
     */
    String name;

    /**
     * Grade obtained in the subject.
     */
    double grade;

    /**
     * Number of ECTS credits assigned to the subject.
     */
    int ects;

    /**
     * Constructs a SubjectClass with the specified name and ECTS credits.
     * The grade is initialized to 0 by default.
     *
     * @param name subject name
     * @param ects number of ECTS credits
     * @pre name != null && !name.isEmpty() && ects > 0
     */
    public SubjectClass(String name, int ects){
        this.name = name;
        this.ects = ects;
        this.grade = 0;
    }

    public String getName(){
        return name;
    }

    public double getGrade(){
        return grade;
    }

    public int getEcts(){
        return ects;
    }

    public void setGrade(double grade){
        this.grade = grade;
    }

    public Subject copy() {
        SubjectClass s = new SubjectClass(this.name, this.ects);
        s.setGrade(this.grade);
        return s;
    }

    public void setEcts(int ects) {
        this.ects = ects;
    }

}
