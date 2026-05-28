package controller;

import java.util.ArrayList;
import model.DataManager;
import model.FileManager;
import model.Instructor;
import model.Term;
import model.Unit;
import model.UnitOffering;

public class UnitOfferingController {

    public boolean addUnitOffering(UnitOffering offering) {
        if (offering == null || offering.getOfferingId().trim().isEmpty()) {
            return false;
        }
        if (searchOfferingById(offering.getOfferingId()) != null) {
            return false;
        }
        DataManager.unitOfferings.add(offering);
        FileManager.saveUnitOfferings(DataManager.unitOfferings);
        return true;
    }

    public UnitOffering createOffering(String offeringId, Unit unit, Instructor instructor, Term term, int capacity) {
        UnitOffering offering = new UnitOffering(offeringId, unit, instructor, term, capacity);
        return addUnitOffering(offering) ? offering : null;
    }

    public UnitOffering searchOfferingById(String offeringId) {
        if (offeringId == null) return null;
        for (UnitOffering offering : DataManager.unitOfferings) {
            if (offering.getOfferingId().equalsIgnoreCase(offeringId.trim())) {
                return offering;
            }
        }
        return null;
    }

    public ArrayList<UnitOffering> filterOfferingsByUnitCode(String unitCode) {
        ArrayList<UnitOffering> results = new ArrayList<>();
        if (unitCode == null) return results;
        for (UnitOffering offering : DataManager.unitOfferings) {
            if (offering.getUnit().getCode().equalsIgnoreCase(unitCode.trim())) {
                results.add(offering);
            }
        }
        return results;
    }

    public void sortOfferingsByUnitCode() {
        DataManager.unitOfferings.sort((o1, o2) -> o1.getUnit().getCode().compareToIgnoreCase(o2.getUnit().getCode()));
        FileManager.saveUnitOfferings(DataManager.unitOfferings);
    }
}
