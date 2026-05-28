package controller;

import model.DataManager;
import model.FileManager;
import model.Term;

public class TermController {

    public boolean addTerm(Term term) {
        if (term == null || term.getTermId().trim().isEmpty() || term.getTermName().trim().isEmpty()) {
            return false;
        }
        if (searchTermById(term.getTermId()) != null) {
            return false;
        }
        DataManager.terms.add(term);
        FileManager.saveTerms(DataManager.terms);
        return true;
    }

    public Term searchTermById(String termId) {
        if (termId == null) return null;
        for (Term term : DataManager.terms) {
            if (term.getTermId().equalsIgnoreCase(termId.trim())) {
                return term;
            }
        }
        return null;
    }

    public void sortTermsByYearAndName() {
        DataManager.terms.sort((t1, t2) -> {
            int yearCompare = Integer.compare(t1.getYear(), t2.getYear());
            if (yearCompare != 0) return yearCompare;
            return t1.getTermName().compareToIgnoreCase(t2.getTermName());
        });
        FileManager.saveTerms(DataManager.terms);
    }
}
