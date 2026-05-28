package model;

public class Term {

    private String termId;
    private String termName;
    private int year;

    public Term(String termId, String termName, int year) {
        this.termId = termId;
        this.termName = termName;
        this.year = year;
    }

    public String getTermId() {
        return termId;
    }

    public String getTermName() {
        return termName;
    }

    public int getYear() {
        return year;
    }

    public void setTermId(String termId) {
        this.termId = termId;
    }

    public void setTermName(String termName) {
        this.termName = termName;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return termId + " - " + termName + " " + year;
    }
}
