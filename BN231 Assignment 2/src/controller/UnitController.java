package controller;

import model.DataManager;
import model.FileManager;
import model.Unit;

public class UnitController {

    public boolean addUnit(Unit unit) {
        if (unit == null || unit.getCode().trim().isEmpty() || unit.getName().trim().isEmpty()) {
            return false;
        }
        if (searchUnitByCode(unit.getCode()) != null) {
            return false;
        }
        DataManager.units.add(unit);
        FileManager.saveUnits(DataManager.units);
        return true;
    }

    // Linear search algorithm
    public Unit searchUnitByCode(String code) {
        if (code == null) return null;
        for (Unit u : DataManager.units) {
            if (u.getCode().equalsIgnoreCase(code.trim())) {
                return u;
            }
        }
        return null;
    }

    // Sorting algorithm
    public void sortUnitsByName() {
        DataManager.units.sort((u1, u2) -> u1.getName().compareToIgnoreCase(u2.getName()));
        FileManager.saveUnits(DataManager.units);
    }
}
